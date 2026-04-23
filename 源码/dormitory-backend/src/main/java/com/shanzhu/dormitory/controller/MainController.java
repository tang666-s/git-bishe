package com.shanzhu.dormitory.controller;

import com.shanzhu.dormitory.common.R;
import com.shanzhu.dormitory.utils.UserContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 主页接口 控制层（JWT版）
 */
@RestController
@RequestMapping("/main")
public class MainController {

    /**
     * 获取身份信息
     */
    @GetMapping("/loadIdentity")
    public R<?> loadIdentity() {

        Object identity = UserContext.getIdentity();

        if (identity != null) {
            return R.success(identity);
        } else {
            return R.error("-1", "加载失败");
        }
    }

    /**
     * 获取个人信息
     */
    @GetMapping("/loadUserInfo")
    public R<?> loadUserInfo() {

        Object user = UserContext.getUser();

        if (user != null) {
            return R.success(user);
        } else {
            return R.error("-1", "加载失败");
        }
    }

    /**
     * 退出登录（JWT无状态）
     */
    @GetMapping("/signOut")
    public R<?> signOut() {
        // JWT模式：退出由前端删除token
        return R.success();
    }
}