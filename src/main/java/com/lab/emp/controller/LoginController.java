package com.lab.emp.controller;

import com.lab.emp.common.Result;
import com.lab.emp.interceptor.LoginInterceptor;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import javax.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {

    private final String username;
    private final String password;

    public LoginController(@Value("${EMP_LOGIN_USERNAME:}") String username,
            @Value("${EMP_LOGIN_PASSWORD:}") String password) {
        this.username = username;
        this.password = password;
    }

    @PostMapping("/login")
    public ResponseEntity<Result<Void>> login(@RequestBody LoginRequest credentials,
            HttpServletRequest request) {
        if (username.isEmpty() || password.isEmpty()) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body(Result.fail(503, "登录账号尚未配置"));
        }

        if (!username.equals(credentials.getUsername()) || credentials.getPassword() == null
                || !MessageDigest.isEqual(password.getBytes(StandardCharsets.UTF_8),
                        credentials.getPassword().getBytes(StandardCharsets.UTF_8))) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Result.fail(401, "账号或密码错误"));
        }

        request.getSession().setAttribute(LoginInterceptor.LOGIN_USER, username);
        request.changeSessionId();
        return ResponseEntity.ok(Result.ok(null));
    }

    public static class LoginRequest {
        private String username;
        private String password;

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }
    }
}
