package com.poly.coachtech.security;

import com.poly.coachtech.entity.User;
import com.poly.coachtech.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Nạp người dùng từ DB cho Spring Security.
 * Quyền được sinh từ role: CLIENT -> ROLE_CLIENT, PT -> ROLE_PT, ADMIN -> ROLE_ADMIN.
 */
@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy người dùng: " + email));

        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getEmail())
                .password(user.getPasswordHash() == null ? "" : user.getPasswordHash())
                .authorities("ROLE_" + user.getRole())
                .accountLocked("LOCKED".equals(user.getStatus()))
                .build();
    }
}
