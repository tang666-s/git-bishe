package com.shanzhu.dormitory.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shanzhu.dormitory.common.R;
import com.shanzhu.dormitory.entity.DormManager;
import com.shanzhu.dormitory.entity.User;
import com.shanzhu.dormitory.service.DormManagerService;
import com.shanzhu.dormitory.utils.JwtUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/dormManager")
public class DormManagerController {

    @Resource
    private DormManagerService dormManagerService;

    /**
     * 宿管登录（JWT版）
     */
    @PostMapping("/login")
    public R<?> login(@RequestBody User user) {

        Object o = dormManagerService.dormManagerLogin(user.getUsername(), user.getPassword());

        if (o == null) {
            return R.error("-1", "用户名或密码错误");
        }

        // 生成 token
        String token = JwtUtils.generateToken(user.getUsername(), "dormManager");

        Map<String, Object> result = new HashMap<>();
        result.put("user", o);
        result.put("token", token);

        return R.success(result);
    }

    /**
     * 宿管添加
     */
    @PostMapping("/add")
    public R<?> add(@RequestBody DormManager dormManager) {
        return dormManagerService.addNewDormManager(dormManager) == 1
                ? R.success()
                : R.error("-1", "添加失败");
    }

    /**
     * 更新
     */
    @PutMapping("/update")
    public R<?> update(@RequestBody DormManager dormManager) {
        return dormManagerService.updateNewDormManager(dormManager) == 1
                ? R.success()
                : R.error("-1", "更新失败");
    }

    /**
     * 删除
     */
    @DeleteMapping("/delete/{username}")
    public R<?> delete(@PathVariable String username) {
        return dormManagerService.deleteDormManager(username) == 1
                ? R.success()
                : R.error("-1", "删除失败");
    }

    /**
     * 查找
     */
    @GetMapping("/find")
    public R<?> findPage(@RequestParam(defaultValue = "1") Integer pageNum,
                         @RequestParam(defaultValue = "10") Integer pageSize,
                         @RequestParam(defaultValue = "") String search) {

        return R.success(dormManagerService.find(pageNum, pageSize, search));
    }
}