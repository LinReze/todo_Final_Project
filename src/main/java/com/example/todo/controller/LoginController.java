package com.example.todo.controller;

import com.example.todo.common.Result;
import com.example.todo.entity.User;
import com.example.todo.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

@RestController
public class LoginController {
    @Resource
    private UserService userService;

    @PostMapping("/login")
    public Result login(@RequestBody User user,HttpSession session){
        if(user.getUsername()==null||user.getUsername().isBlank()||user.getPassword()==null||user.getPassword().isBlank()){
            return Result.fail("用户名和密码不能为空!");
        }

        User loginUser = userService.login(user.getUsername(),user.getPassword());
        if(loginUser == null){
            return Result.fail("用户名或密码错误");
        }

        loginUser.setPassword(null);
        session.setAttribute("loginUser",loginUser);
        return Result.success(" 欢迎您,",loginUser);
    }
    @PostMapping("/logout")
    public Result logout(HttpSession session){
        session.invalidate();
        return Result.success("您已退出",null);
    }

    @PostMapping("/register")
    public Result register(@RequestBody User user) {
        String username = user.getUsername() == null ? "" : user.getUsername().trim();
        String password = user.getPassword() == null ? "" : user.getPassword().trim();

        if (username.isBlank() || password.isBlank()) {
            return Result.fail("用户名和密码不能为空");
        }
        if (username.length() < 3 || password.length() < 6) {
            return Result.fail("用户名至少 3 位，密码至少 6 位");
        }

        boolean ok = userService.register(username, password);
        return ok ? Result.success("注册成功", null) : Result.fail("用户名已存在");
    }

}
