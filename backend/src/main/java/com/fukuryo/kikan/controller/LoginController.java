package com.fukuryo.kikan.controller;

import com.fukuryo.kikan.common.ViewResult;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
public class LoginController {

    private static final String ADMIN_USER = "admin";
    private static final String ADMIN_PASS = "123456";

    @PostMapping("/login")
    public ResponseEntity<ViewResult<Map<String, String>>> login(@RequestBody Map<String, String> params) {
        String username = params.get("username");
        String password = params.get("password");

        ViewResult<Map<String, String>> result = new ViewResult<>();
        if (ADMIN_USER.equals(username) && ADMIN_PASS.equals(password)) {
            String token = UUID.randomUUID().toString();
            Map<String, String> data = new HashMap<>();
            data.put("token", token);
            data.put("username", username);
            result.setCode("0000");
            result.setData(data);
            return ResponseEntity.ok(result);
        } else {
            result.setCode("9999");
            result.setMessage("用户名或密码错误");
            return ResponseEntity.ok(result);
        }
    }

    @GetMapping("/user/info")
    public ResponseEntity<ViewResult<Map<String, String>>> getUserInfo(@RequestHeader(value = "Authorization", required = false) String auth) {
        ViewResult<Map<String, String>> result = new ViewResult<>();
        if (auth != null && auth.startsWith("Bearer ")) {
            Map<String, String> data = new HashMap<>();
            data.put("username", ADMIN_USER);
            data.put("role", "管理员");
            result.setCode("0000");
            result.setData(data);
        } else {
            result.setCode("9999");
            result.setMessage("未登录");
        }
        return ResponseEntity.ok(result);
    }
}
