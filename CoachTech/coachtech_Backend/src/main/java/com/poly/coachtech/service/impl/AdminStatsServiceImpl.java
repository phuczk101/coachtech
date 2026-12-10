package com.poly.coachtech.service.impl;

import com.poly.coachtech.dto.StatisticsResponse;
import com.poly.coachtech.dto.VisitSummaryResponse;
import com.poly.coachtech.entity.AccessLog;
import com.poly.coachtech.repository.AccessLogRepository;
import com.poly.coachtech.service.AdminStatsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AdminStatsServiceImpl implements AdminStatsService {

    private final AccessLogRepository accessLogRepository;

    @Override
    public StatisticsResponse getStatistics(String range) {
        String r = range == null ? "day" : range.trim().toLowerCase();
        LocalDateTime now = LocalDateTime.now();

        LocalDateTime start;
        int bucketCount;
        String[] fixedLabels = null;

        switch (r) {
            case "day" -> { // hôm nay, chia theo 24 giờ
                start = now.toLocalDate().atStartOfDay();
                bucketCount = 24;
            }
            case "week" -> { // tuần này, chia theo 7 ngày (T2 -> CN)
                start = now.toLocalDate()
                        .with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
                        .atStartOfDay();
                bucketCount = 7;
                fixedLabels = new String[]{"T2", "T3", "T4", "T5", "T6", "T7", "CN"};
            }
            case "month" -> { // tháng này, chia theo từng ngày
                start = now.toLocalDate().withDayOfMonth(1).atStartOfDay();
                bucketCount = now.toLocalDate().lengthOfMonth();
            }
            case "year" -> { // năm nay, chia theo 12 tháng
                start = now.toLocalDate().withDayOfYear(1).atStartOfDay();
                bucketCount = 12;
            }
            default -> throw new RuntimeException("Mốc thời gian không hợp lệ (day/week/month/year)");
        }

        // Khoảng [start, end) của kỳ
        LocalDateTime end = switch (r) {
            case "day" -> start.plusDays(1);
            case "week" -> start.plusWeeks(1);
            case "month" -> start.plusMonths(1);
            default -> start.plusYears(1);
        };

        List<AccessLog> logs = accessLogRepository.findByAccessedAtBetween(start, end.minusNanos(1));

        // Khởi tạo các bucket
        long[] counts = new long[bucketCount];
        long[] loggedIn = new long[bucketCount];
        long[] guest = new long[bucketCount];

        for (AccessLog log : logs) {
            LocalDateTime t = log.getAccessedAt();
            int index = switch (r) {
                case "day" -> t.getHour();
                case "week" -> t.getDayOfWeek().getValue() - 1;   // T2 = 0
                case "month" -> t.getDayOfMonth() - 1;
                default -> t.getMonthValue() - 1;                  // tháng 1 = 0
            };
            if (index < 0 || index >= bucketCount) continue;

            counts[index]++;
            if (log.getUserEmail() != null) loggedIn[index]++;
            else guest[index]++;
        }

        // Tạo danh sách kết quả
        List<StatisticsResponse.StatItem> items = new ArrayList<>();
        long total = 0, totalLoggedIn = 0, totalGuest = 0;

        for (int i = 0; i < bucketCount; i++) {
            String label = buildLabel(r, i, fixedLabels, start);
            items.add(StatisticsResponse.StatItem.builder()
                    .label(label)
                    .count(counts[i])
                    .loggedInCount(loggedIn[i])
                    .guestCount(guest[i])
                    .build());
            total += counts[i];
            totalLoggedIn += loggedIn[i];
            totalGuest += guest[i];
        }

        return StatisticsResponse.builder()
                .range(r)
                .total(total)
                .loggedInCount(totalLoggedIn)
                .guestCount(totalGuest)
                .items(items)
                .build();
    }

    @Override
    public VisitSummaryResponse getSummary() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startOfDay = now.toLocalDate().atStartOfDay();
        LocalDateTime startOfWeek = now.toLocalDate()
                .with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)).atStartOfDay();
        LocalDateTime startOfMonth = now.toLocalDate().withDayOfMonth(1).atStartOfDay();
        LocalDateTime startOfYear = now.toLocalDate().withDayOfYear(1).atStartOfDay();
        LocalDateTime end = now.toLocalDate().atTime(LocalTime.MAX);

        return VisitSummaryResponse.builder()
                .today(countBetween(startOfDay, end))
                .week(countBetween(startOfWeek, end))
                .month(countBetween(startOfMonth, end))
                .year(countBetween(startOfYear, end))
                .build();
    }

    private long countBetween(LocalDateTime start, LocalDateTime end) {
        return accessLogRepository.findByAccessedAtBetween(start, end).size();
    }

    private String buildLabel(String range, int i, String[] fixedLabels, LocalDateTime start) {
        return switch (range) {
            case "day" -> String.format("%02dh", i);
            case "week" -> fixedLabels[i];
            case "month" -> {
                LocalDateTime d = start.plusDays(i);
                yield String.format("%02d/%02d", d.getDayOfMonth(), d.getMonthValue());
            }
            default -> "T" + (i + 1);
        };
    }
}
