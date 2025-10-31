package com.test.GUI.controller;

import com.test.GUI.entity.User;
import com.test.GUI.service.UserService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

    @Autowired
    UserService userService;

    // Khi khởi động app, tự tạo admin nếu chưa có
    @PostConstruct
    public void initAdmin() {
        userService.createAdminIfNotExist();
    }

    @GetMapping("/login")
    public String loginPage(@RequestParam(value = "error", required = false) String error,
                            @RequestParam(value = "logout", required = false) String logout
                            , Model model) {
        if (error != null) {
            model.addAttribute("error", "Tên đăng nhập hoặc mật khẩu không đúng!");
        }
        if(logout != null) {
            model.addAttribute("message", "Bạn đã đăng xuất thành công.");
        }

        return "login"; // login.html
    }
}
