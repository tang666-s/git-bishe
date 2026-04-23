package com.shanzhu.dormitory.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shanzhu.dormitory.common.R;
import com.shanzhu.dormitory.entity.Student;
import com.shanzhu.dormitory.entity.User;
import com.shanzhu.dormitory.service.StudentService;
import com.shanzhu.dormitory.utils.JwtUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/stu")
public class StudentController {

    @Resource
    private StudentService studentService;

    /**
     * 学生登录（JWT版）
     */
    @PostMapping("/login")
    public R<?> login(@RequestBody User user) {

        Object o = studentService.stuLogin(user.getUsername(), user.getPassword());

        if (o == null) {
            return R.error("-1", "用户名或密码错误");
        }

        // 生成 token
        String token = JwtUtils.generateToken(user.getUsername(), "stu");

        Map<String, Object> result = new HashMap<>();
        result.put("user", o);
        result.put("token", token);

        return R.success(result);
    }

    /**
     * 添加学生信息
     */
    @PostMapping("/add")
    public R<?> add(@RequestBody Student student) {
        return studentService.addNewStudent(student) == 1
                ? R.success()
                : R.error("-1", "添加失败");
    }

    /**
     * 更新学生信息
     */
    @PutMapping("/update")
    public R<?> update(@RequestBody Student student) {
        return studentService.updateNewStudent(student) == 1
                ? R.success()
                : R.error("-1", "更新失败");
    }

    /**
     * 删除学生
     */
    @DeleteMapping("/delete/{username}")
    public R<?> delete(@PathVariable String username) {
        return studentService.deleteStudent(username) == 1
                ? R.success()
                : R.error("-1", "删除失败");
    }

    /**
     * 查找学生
     */
    @GetMapping("/find")
    public R<?> findPage(@RequestParam(defaultValue = "1") Integer pageNum,
                         @RequestParam(defaultValue = "10") Integer pageSize,
                         @RequestParam(defaultValue = "") String search) {

        return R.success(studentService.find(pageNum, pageSize, search));
    }

    /**
     * 学生统计
     */
    @GetMapping("/stuNum")
    public R<?> stuNum() {
        return R.success(studentService.stuNum());
    }

    /**
     * 学生信息查询
     */
    @GetMapping("/exist/{value}")
    public R<?> exist(@PathVariable String value) {
        Student student = studentService.stuInfo(value);

        return student != null
                ? R.success(student)
                : R.error("-1", "不存在该学生");
    }
}