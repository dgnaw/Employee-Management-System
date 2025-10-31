package com.test.GUI.service;

import com.test.GUI.entity.User;
import com.test.GUI.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    private static final String DEFAULT_ADMIN = "admin";
    private static final String DEFAULT_PASS = "2005";


    // Tạo admin mặc định nếu chưa có
    public void createAdminIfNotExist() {
        Optional<User> adminOpt = userRepository.findByUsername(DEFAULT_ADMIN);
        String encodedNewPass = encoder.encode(DEFAULT_PASS);

        if (adminOpt.isEmpty()) {
            // 🟢 Chưa có admin → tạo mới
            User admin = new User();
            admin.setUsername(DEFAULT_ADMIN);
            admin.setPassword(encodedNewPass);
            userRepository.save(admin);
            System.out.println("✅ Đã tạo tài khoản admin mặc định: " + DEFAULT_ADMIN + " / " + DEFAULT_PASS);
        } else {
            // 🟠 Đã có admin → kiểm tra xem có khớp mật khẩu code không
            User admin = adminOpt.get();
            if (!encoder.matches(DEFAULT_PASS, admin.getPassword())) {
                admin.setPassword(encodedNewPass);
                userRepository.save(admin);
                System.out.println("Đã cập nhật lại mật khẩu admin theo code: " + DEFAULT_PASS);
            } else {
                System.out.println("Mật khẩu admin đã đúng, không cần cập nhật.");
            }
        }
    }

    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }




}
