-- =============================================
-- SEED THÊM 10 BÀI TẬP VÀO KHO BÀI TẬP
-- File này KHÔNG tạo lại database, chỉ thêm / sửa dữ liệu.
-- Chạy an toàn nhiều lần: nếu bài đã tồn tại thì chỉ cập nhật,
-- nếu chưa có thì mới INSERT (không bị nhân đôi dữ liệu).
-- =============================================

USE [CoachTechDB];
GO

-- Nếu có tài khoản admin seed thì gán người tạo, không thì để NULL
DECLARE @admin VARCHAR(150) = (SELECT [email] FROM [dbo].[users] WHERE [email] = 'admin@coachtech.vn');

-- =============================================
-- 1) Overhead Barbell Press (Vai)
-- =============================================
UPDATE [dbo].[exercises]
SET [name] = N'Overhead Barbell Press (Đẩy vai với đòn tạ)',
    [muscle_group] = N'Vai',
    [synergist_muscles] = N'Tay sau, Cầu vai',
    [equipment] = N'Đòn tạ Barbell',
    [instructions] = N'Đứng thẳng, cầm đòn tạ ngang vai rộng hơn vai. Đẩy thẳng tạ lên qua đầu, hạ xuống có kiểm soát về ngang cằm.',
    [injury_warnings] = N'Không võng lưng dưới; gồng bụng trong suốt động tác.'
WHERE [name] LIKE N'Overhead Barbell Press%';

IF @@ROWCOUNT = 0
    INSERT INTO [dbo].[exercises] ([name], [muscle_group], [synergist_muscles], [equipment], [instructions], [injury_warnings], [created_by])
    VALUES (N'Overhead Barbell Press (Đẩy vai với đòn tạ)', N'Vai', N'Tay sau, Cầu vai', N'Đòn tạ Barbell',
            N'Đứng thẳng, cầm đòn tạ ngang vai rộng hơn vai. Đẩy thẳng tạ lên qua đầu, hạ xuống có kiểm soát về ngang cằm.',
            N'Không võng lưng dưới; gồng bụng trong suốt động tác.', @admin);

-- =============================================
-- 2) Cable Face Pull (Vai)
-- =============================================
UPDATE [dbo].[exercises]
SET [name] = N'Cable Face Pull (Kéo cáp tập vai sau)',
    [muscle_group] = N'Vai',
    [synergist_muscles] = N'Cầu vai, Lưng trên',
    [equipment] = N'Máy cáp + dây thừng',
    [instructions] = N'Đặt dây cáp ngang mặt, nắm hai đầu dây kéo về phía mặt, đưa hai khuỷu tay ra ngoài ở cuối động tác.',
    [injury_warnings] = N'Dùng mức tạ vừa phải, tránh giật cầu vai.'
WHERE [name] LIKE N'Cable Face Pull%';

IF @@ROWCOUNT = 0
    INSERT INTO [dbo].[exercises] ([name], [muscle_group], [synergist_muscles], [equipment], [instructions], [injury_warnings], [created_by])
    VALUES (N'Cable Face Pull (Kéo cáp tập vai sau)', N'Vai', N'Cầu vai, Lưng trên', N'Máy cáp + dây thừng',
            N'Đặt dây cáp ngang mặt, nắm hai đầu dây kéo về phía mặt, đưa hai khuỷu tay ra ngoài ở cuối động tác.',
            N'Dùng mức tạ vừa phải, tránh giật cầu vai.', @admin);

-- =============================================
-- 3) Dumbbell Hammer Curl (Tay)
-- =============================================
UPDATE [dbo].[exercises]
SET [name] = N'Dumbbell Hammer Curl (Cuộn búa tạ đơn)',
    [muscle_group] = N'Tay',
    [synergist_muscles] = N'Cẳng tay, Tay trước',
    [equipment] = N'Tạ đơn',
    [instructions] = N'Đứng thẳng, hai lòng bàn tay hướng vào nhau, cuộn tạ lên giữ khuỷu tay sát sườn rồi hạ chậm.',
    [injury_warnings] = N'Không dùng đà võng lưng để nâng tạ.'
WHERE [name] LIKE N'Dumbbell Hammer Curl%';

IF @@ROWCOUNT = 0
    INSERT INTO [dbo].[exercises] ([name], [muscle_group], [synergist_muscles], [equipment], [instructions], [injury_warnings], [created_by])
    VALUES (N'Dumbbell Hammer Curl (Cuộn búa tạ đơn)', N'Tay', N'Cẳng tay, Tay trước', N'Tạ đơn',
            N'Đứng thẳng, hai lòng bàn tay hướng vào nhau, cuộn tạ lên giữ khuỷu tay sát sườn rồi hạ chậm.',
            N'Không dùng đà võng lưng để nâng tạ.', @admin);

-- =============================================
-- 4) Triceps Rope Pushdown (Tay)
-- =============================================
UPDATE [dbo].[exercises]
SET [name] = N'Triceps Rope Pushdown (Kéo dây tập tay sau)',
    [muscle_group] = N'Tay',
    [synergist_muscles] = N'Tay sau, Cẳng tay',
    [equipment] = N'Máy cáp + dây thừng',
    [instructions] = N'Đứng thẳng trước máy, giữ khuỷu tay sát sườn, kéo dây xuống và duỗi thẳng tay ở điểm cuối.',
    [injury_warnings] = N'Không để khuỷu tay văng ra ngoài khi đẩy.'
WHERE [name] LIKE N'Triceps Rope Pushdown%';

IF @@ROWCOUNT = 0
    INSERT INTO [dbo].[exercises] ([name], [muscle_group], [synergist_muscles], [equipment], [instructions], [injury_warnings], [created_by])
    VALUES (N'Triceps Rope Pushdown (Kéo dây tập tay sau)', N'Tay', N'Tay sau, Cẳng tay', N'Máy cáp + dây thừng',
            N'Đứng thẳng trước máy, giữ khuỷu tay sát sườn, kéo dây xuống và duỗi thẳng tay ở điểm cuối.',
            N'Không để khuỷu tay văng ra ngoài khi đẩy.', @admin);

-- =============================================
-- 5) Leg Press (Chân)
-- =============================================
UPDATE [dbo].[exercises]
SET [name] = N'Leg Press (Đạp chân bằng máy)',
    [muscle_group] = N'Chân',
    [synergist_muscles] = N'Mông, Đùi sau',
    [equipment] = N'Máy Leg Press',
    [instructions] = N'Đặt chân lên bàn đạp rộng bằng vai, hạ từ từ cho tới khi gối vuông góc 90 độ rồi đạp mạnh lên, không khóa gối ở điểm cuối.',
    [injury_warnings] = N'Không hạ quá sâu gây cong lưng dưới; không khóa cứng khớp gối.'
WHERE [name] LIKE N'Leg Press%';

IF @@ROWCOUNT = 0
    INSERT INTO [dbo].[exercises] ([name], [muscle_group], [synergist_muscles], [equipment], [instructions], [injury_warnings], [created_by])
    VALUES (N'Leg Press (Đạp chân bằng máy)', N'Chân', N'Mông, Đùi sau', N'Máy Leg Press',
            N'Đặt chân lên bàn đạp rộng bằng vai, hạ từ từ cho tới khi gối vuông góc 90 độ rồi đạp mạnh lên, không khóa gối ở điểm cuối.',
            N'Không hạ quá sâu gây cong lưng dưới; không khóa cứng khớp gối.', @admin);

-- =============================================
-- 6) Leg Extension (Chân)
-- =============================================
UPDATE [dbo].[exercises]
SET [name] = N'Leg Extension (Duỗi gối tập đùi trước)',
    [muscle_group] = N'Chân',
    [synergist_muscles] = N'Đùi trước',
    [equipment] = N'Máy Leg Extension',
    [instructions] = N'Ngồi cố định, đặt cổ chân trên đệm, duỗi thẳng chân lên rồi hạ chậm về vị trí ban đầu.',
    [injury_warnings] = N'Tránh dùng đà; mức tạ nhẹ để bảo vệ khớp gối.'
WHERE [name] LIKE N'Leg Extension%';

IF @@ROWCOUNT = 0
    INSERT INTO [dbo].[exercises] ([name], [muscle_group], [synergist_muscles], [equipment], [instructions], [injury_warnings], [created_by])
    VALUES (N'Leg Extension (Duỗi gối tập đùi trước)', N'Chân', N'Đùi trước', N'Máy Leg Extension',
            N'Ngồi cố định, đặt cổ chân trên đệm, duỗi thẳng chân lên rồi hạ chậm về vị trí ban đầu.',
            N'Tránh dùng đà; mức tạ nhẹ để bảo vệ khớp gối.', @admin);

-- =============================================
-- 7) Seated Cable Row (Lưng)
-- =============================================
UPDATE [dbo].[exercises]
SET [name] = N'Seated Cable Row (Ngồi kéo cáp tập lưng)',
    [muscle_group] = N'Lưng',
    [synergist_muscles] = N'Tay trước, Cầu vai',
    [equipment] = N'Máy cáp',
    [instructions] = N'Ngồi thẳng lưng, kéo tay cầm về phía bụng, siết bả vai ở điểm cuối rồi thả chậm.',
    [injury_warnings] = N'Không đưa người về trước/sau quá mạnh để lấy đà.'
WHERE [name] LIKE N'Seated Cable Row%';

IF @@ROWCOUNT = 0
    INSERT INTO [dbo].[exercises] ([name], [muscle_group], [synergist_muscles], [equipment], [instructions], [injury_warnings], [created_by])
    VALUES (N'Seated Cable Row (Ngồi kéo cáp tập lưng)', N'Lưng', N'Tay trước, Cầu vai', N'Máy cáp',
            N'Ngồi thẳng lưng, kéo tay cầm về phía bụng, siết bả vai ở điểm cuối rồi thả chậm.',
            N'Không đưa người về trước/sau quá mạnh để lấy đà.', @admin);

-- =============================================
-- 8) Pull-Up (Lưng)
-- =============================================
UPDATE [dbo].[exercises]
SET [name] = N'Pull-Up (Kéo xà đơn)',
    [muscle_group] = N'Lưng',
    [synergist_muscles] = N'Tay trước, Vai sau',
    [equipment] = N'Xà đơn',
    [instructions] = N'Treo người trên xà, lòng bàn tay hướng ra ngoài, kéo người lên cho tới khi cằm ngang xà rồi hạ chậm.',
    [injury_warnings] = N'Không giật người bằng đà; dùng bàn trợ giúp nếu mới tập.'
WHERE [name] LIKE N'Pull-Up%';

IF @@ROWCOUNT = 0
    INSERT INTO [dbo].[exercises] ([name], [muscle_group], [synergist_muscles], [equipment], [instructions], [injury_warnings], [created_by])
    VALUES (N'Pull-Up (Kéo xà đơn)', N'Lưng', N'Tay trước, Vai sau', N'Xà đơn',
            N'Treo người trên xà, lòng bàn tay hướng ra ngoài, kéo người lên cho tới khi cằm ngang xà rồi hạ chậm.',
            N'Không giật người bằng đà; dùng bàn trợ giúp nếu mới tập.', @admin);

-- =============================================
-- 9) Hanging Leg Raise (Bụng)
-- =============================================
UPDATE [dbo].[exercises]
SET [name] = N'Hanging Leg Raise (Treo người nâng chân)',
    [muscle_group] = N'Bụng',
    [synergist_muscles] = N'Cơ hip, Tay trước',
    [equipment] = N'Xà đơn',
    [instructions] = N'Treo người trên xà, giữ thân thẳng, nâng hai chân lên song song sàn rồi hạ chậm.',
    [injury_warnings] = N'Tránh đưa chân bằng đà; nếu đau lưng dưới khi hạ chân thì giảm biên độ.'
WHERE [name] LIKE N'Hanging Leg Raise%';

IF @@ROWCOUNT = 0
    INSERT INTO [dbo].[exercises] ([name], [muscle_group], [synergist_muscles], [equipment], [instructions], [injury_warnings], [created_by])
    VALUES (N'Hanging Leg Raise (Treo người nâng chân)', N'Bụng', N'Cơ hip, Tay trước', N'Xà đơn',
            N'Treo người trên xà, giữ thân thẳng, nâng hai chân lên song song sàn rồi hạ chậm.',
            N'Tránh đưa chân bằng đà; nếu đau lưng dưới khi hạ chân thì giảm biên độ.', @admin);

-- =============================================
-- 10) Russian Twist (Bụng)
-- =============================================
UPDATE [dbo].[exercises]
SET [name] = N'Russian Twist (Xoay người tập bụng)',
    [muscle_group] = N'Bụng',
    [synergist_muscles] = N'Cơ liên sườn, Lưng dưới',
    [equipment] = N'Tạ đơn / bóng tạ',
    [instructions] = N'Ngồi trên sàn, đưa chân hơi lên, giữ lưng thẳng và xoay thân sang hai bên có kiểm soát.',
    [injury_warnings] = N'Không xoay quá mạnh với tạ nặng; chạm chân xuống sàn nếu chưa quen.'
WHERE [name] LIKE N'Russian Twist%';

IF @@ROWCOUNT = 0
    INSERT INTO [dbo].[exercises] ([name], [muscle_group], [synergist_muscles], [equipment], [instructions], [injury_warnings], [created_by])
    VALUES (N'Russian Twist (Xoay người tập bụng)', N'Bụng', N'Cơ liên sườn, Lưng dưới', N'Tạ đơn / bóng tạ',
            N'Ngồi trên sàn, đưa chân hơi lên, giữ lưng thẳng và xoay thân sang hai bên có kiểm soát.',
            N'Không xoay quá mạnh với tạ nặng; chạm chân xuống sàn nếu chưa quen.', @admin);
GO

-- =============================================
-- KIỂM TRA KẾT QUẢ
-- =============================================
SELECT [id], [name], [muscle_group], [equipment]
FROM [dbo].[exercises]
ORDER BY [id] DESC;
GO
