package org.example.timeflow.controller;

import org.example.timeflow.dto.*;
import org.example.timeflow.entity.User;
import org.example.timeflow.service.UserService;
import org.example.timeflow.service.VerificationService;
import org.example.timeflow.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        try {
            User savedUser = userService.register(user);
            return ResponseEntity.ok(savedUser);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            String token = userService.login(request.getUsername(), request.getPassword());
            return ResponseEntity.ok(new JwtResponse(token));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestHeader("Authorization") String token) {
        String username = jwtUtil.getUsernameFromToken(token.substring(7));
        userService.logout(username);
        return ResponseEntity.ok("注销成功");
    }


    @Autowired
    private VerificationService verificationService;

    @PostMapping("/email/verify")
    public ApiResponse<String> verifyEmailCode(@RequestBody VerifyEmailCodeRequest request) {
        try {
            boolean isValid = verificationService.verifyCode(
                    request.getEmail(),
                    request.getScene(),
                    request.getCode()
            );

            if (isValid) {
                return ApiResponse.success("验证码验证成功");
            } else {
                return ApiResponse.error("验证码错误或已过期");
            }
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    // 添加注册时验证邮箱的接口
    @PostMapping("/register-with-email")
    public ResponseEntity<?> registerWithEmail(@RequestBody RegisterWithEmailRequest request) {
        try {
            // 1. 验证邮箱验证码
            boolean codeValid = verificationService.verifyCode(
                    request.getEmail(),
                    EmailCodeScene.REGISTER,
                    request.getCode()
            );

            if (!codeValid) {
                return ResponseEntity.badRequest().body("验证码错误或已过期");
            }

            // 2. 创建用户
            User user = new User();
            user.setUsername(request.getUsername());
            user.setPassword(request.getPassword());
            user.setEmail(request.getEmail());

            User savedUser = userService.register(user);
            return ResponseEntity.ok(savedUser);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 在AuthController中添加以下方法
    @PostMapping("/email/send")
    public ApiResponse<String> sendEmailCode(@RequestBody SendEmailCodeRequest request) {
        try {
            verificationService.sendCode(request.getToAddress(), request.getScene());
            return ApiResponse.success("验证码发送成功");
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }
}