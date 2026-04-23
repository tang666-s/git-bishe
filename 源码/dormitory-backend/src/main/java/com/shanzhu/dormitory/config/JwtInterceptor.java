package com.shanzhu.dormitory.config;

import com.shanzhu.dormitory.entity.*;
import com.shanzhu.dormitory.service.*;
import com.shanzhu.dormitory.utils.JwtUtils;
import com.shanzhu.dormitory.utils.UserContext;
import io.jsonwebtoken.Claims;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Component
public class JwtInterceptor implements HandlerInterceptor {

    @Resource
    private AdminService adminService;

    @Resource
    private StudentService studentService;

    @Resource
    private DormManagerService dormManagerService;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {

        String uri = request.getRequestURI();

        // 放行登录接口
        if (uri.contains("/login")) return true;

        String token = request.getHeader("token");

        // ===== debug（必须保留）=====
        System.out.println("URI = " + uri);
        System.out.println("TOKEN = " + token);

        if (token == null || token.isEmpty()) {
            response.setStatus(401);
            return false;
        }

        try {
            Claims claims = JwtUtils.parseToken(token);

            String username = claims.getSubject();
            String identity = claims.get("identity", String.class);

            System.out.println("identity = " + identity);

            Object user;

            switch (identity) {

                case "admin":
                    user = adminService.lambdaQuery()
                            .eq(Admin::getUsername, username)
                            .one();
                    break;

                case "stu":
                case "student":
                    user = studentService.lambdaQuery()
                            .eq(Student::getUsername, username)
                            .one();
                    break;

                case "dormManager":
                    user = dormManagerService.lambdaQuery()
                            .eq(DormManager::getUsername, username)
                            .one();
                    break;

                default:
                    response.setStatus(403);
                    return false;
            }

            if (user == null) {
                response.setStatus(401);
                return false;
            }

            UserContext.setUser(user);
            UserContext.setIdentity(identity);

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(401);
            return false;
        }
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        UserContext.clear();
    }
}