package com.poly.coachtech.controller;

import com.poly.coachtech.dto.ApiResponse;
import com.poly.coachtech.dto.PtClientResponse;
import com.poly.coachtech.dto.PtClientUpdateRequest;
import com.poly.coachtech.security.AccessGuard;
import com.poly.coachtech.service.PtClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * UC-15: PT quản lý học viên. Chỉ thao tác trên học viên thuộc quyền quản lý của mình.
 */
@RestController
@RequestMapping("/api/pt-clients")
@RequiredArgsConstructor
public class PtClientAPI {

    private final PtClientService service;
    private final AccessGuard accessGuard;

    private String roleOf(Authentication auth) {
        return auth.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .filter(a -> a.startsWith("ROLE_"))
                .map(a -> a.substring(5))
                .findFirst().orElse("PT");
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<PtClientResponse>>> findByPt(@RequestParam String ptEmail,
                                                                        Authentication auth) {
        accessGuard.requireSelfOrAdmin(ptEmail, auth.getName(), roleOf(auth));
        return ResponseEntity.ok(ApiResponse.ok("Lấy danh sách học viên thành công",
                service.findByPt(ptEmail)));
    }

    @GetMapping("/client/{email}")
    public ResponseEntity<ApiResponse<List<PtClientResponse>>> findByClient(@PathVariable String email,
                                                                            Authentication auth) {
        accessGuard.requireSelfOrAdmin(email, auth.getName(), roleOf(auth));
        return ResponseEntity.ok(ApiResponse.ok("Lấy danh sách PT thành công",
                service.findByClient(email)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PtClientResponse>> findById(@PathVariable Long id,
                                                                  Authentication auth) {
        accessGuard.requirePtOwner(accessGuard.getPtClient(id).getPtEmail(),
                auth.getName(), roleOf(auth));
        return ResponseEntity.ok(ApiResponse.ok("Lấy học viên thành công", service.findById(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<PtClientResponse>> update(@PathVariable Long id,
                                                                Authentication auth,
                                                                @RequestBody PtClientUpdateRequest request) {
        accessGuard.requirePtOwner(accessGuard.getPtClient(id).getPtEmail(),
                auth.getName(), roleOf(auth));
        return ResponseEntity.ok(ApiResponse.ok("Cập nhật học viên thành công",
                service.update(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id, Authentication auth) {
        accessGuard.requirePtOwner(accessGuard.getPtClient(id).getPtEmail(),
                auth.getName(), roleOf(auth));
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.ok());
    }
}
