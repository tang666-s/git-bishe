package com.shanzhu.dormitory.controller;

import com.shanzhu.dormitory.common.R;
import com.shanzhu.dormitory.entity.Admin;
import com.shanzhu.dormitory.entity.User;
import com.shanzhu.dormitory.service.AdminService;
import com.shanzhu.dormitory.utils.JwtUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Resource
    private AdminService adminService;

    /**
     * 管理员登录（JWT版）
     */
    @PostMapping("/login")
    public R<?> login(@RequestBody User user) {

        Object admin = adminService.adminLogin(user.getUsername(), user.getPassword());

        if (admin == null) {
            return R.error("-1", "用户名或密码错误");
        }

        // ✅ 生成 token（只保留JWT）
        String token = JwtUtils.generateToken(user.getUsername(), "admin");

        // 返回结构
        Map<String, Object> result = new HashMap<>();
        result.put("user", admin);
        result.put("token", token);

        return R.success(result);
    }

    /**
     * 管理员信息更新
     */
    @PutMapping("/update")
    public R<?> update(@RequestBody Admin admin) {
        int i = adminService.updateAdmin(admin);

        if (i == 1) {
            return R.success();
        } else {
            return R.error("-1", "更新失败");
        }
    }
}