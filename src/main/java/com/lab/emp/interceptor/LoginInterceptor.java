package com.lab.emp.interceptor;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.lab.emp.common.Result;
import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.springframework.web.cors.CorsUtils;
import org.springframework.web.servlet.HandlerInterceptor;

public class LoginInterceptor implements HandlerInterceptor {

    public static final String LOGIN_USER = "loginUser";

    private static final ObjectMapper RESPONSE_MAPPER = new ObjectMapper();

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws IOException {
        if (CorsUtils.isPreFlightRequest(request)) {
            return true;
        }

        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute(LOGIN_USER) != null) {
            return true;
        }

        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json;charset=UTF-8");
        RESPONSE_MAPPER.writeValue(response.getWriter(),
                Result.fail(HttpServletResponse.SC_UNAUTHORIZED, "请先登录"));
        return false;
    }
}
