package com.example.todo.controller;
import com.example.todo.common.Result;
import com.example.todo.entity.Category;
import com.example.todo.entity.User;
import com.example.todo.service.CategoryService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

@RestController
public class CategoryController {
    @Resource
    private CategoryService categoryService;

    @GetMapping("/categories")
    public Result list(HttpSession session){
        User loginUser = (User) session.getAttribute("loginUser");
        if(loginUser == null) return Result.fail("请先登录");
        return Result.success("查询成功",categoryService.list(loginUser.getId()));
    }

    @PostMapping("/category")
    public Result add(@RequestBody Category category, HttpSession session){
        User loginUser = (User) session.getAttribute("loginUser");
        if(loginUser == null) return Result.fail("请先登录");
        String name = category.getName() == null ? "" : category.getName().trim();
        if(name.isBlank()) return Result.fail("分类名称不能为空");
        if(name.length()>20) return Result.fail("分类名称最多20字");
        boolean ok = categoryService.add(name, loginUser.getId());
        return ok ? Result.success("新增成功",null) : Result.fail("该分类已存在");
    }

    @DeleteMapping("/category/{id}")
    public Result delete(@PathVariable Integer id, HttpSession session){
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) return Result.fail("请先登录");
        boolean ok = categoryService.delete(id, loginUser.getId());
        return ok ?Result.success("删除成功",null) : Result.fail("该分类不存在或权限不够！");
    }
}
