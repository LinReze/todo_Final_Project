package com.example.todo.controller;

import com.example.todo.common.Result;
import com.example.todo.entity.Todo;
import com.example.todo.entity.User;
import com.example.todo.service.TodoService;
import com.example.todo.service.CategoryService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

@RestController
public class TodoController {
    @Resource
    private TodoService todoService;
    @Resource
    private CategoryService categoryService;

    //find do
    @GetMapping("/todos")
    public Result list(@RequestParam(required = false) Integer status,
                       @RequestParam(required = false) Integer categoryId,
                       HttpSession session) {
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return Result.fail("请先登录");
        }
        return Result.success("查询成功", todoService.list(loginUser.getId(), status,categoryId));
    }

    //add do
    @PostMapping("/todo")
    public Result add(@RequestBody Todo todo, HttpSession session) {
        User  loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return Result.fail("请先登录");
        }
        if (todo.getTitle() == null || todo.getTitle().isBlank()) {
            return Result.fail("任务内容不能为空！");
        }
        if(todo.getCategoryId()!=null && !categoryService.exists(todo.getCategoryId(),loginUser.getId())){
            return Result.fail("分类不存在");
        }
        todo.setUserId(loginUser.getId());
        todoService.add(todo);
        return Result.success("新增成功",todo);
    }

    //alther do
    @PutMapping("/todo")
    public Result update(@RequestBody Todo todo, HttpSession session) {
        User  loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return Result.fail("请先登录！");
        }
        if(todo.getId()==null){
            return Result.fail("任务id不能为空！");
        }
        if(todo.getCategoryId() != null && !categoryService.exists(todo.getCategoryId(),loginUser.getId())){
            return Result.fail("分类不存在");
        }
        boolean ok = todoService.update(todo, loginUser.getId());
        return ok ? Result.success("修改成功", null) : Result.fail("请检查该任务是否存在，或您的权限无法修改");

    }

    //del do
    @DeleteMapping("/todo/{id}")
    public Result delete(@PathVariable Integer id, HttpSession session) {
        User  loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return Result.fail("请先登录！");
        }
        boolean ok = todoService.delete(id, loginUser.getId());
        return ok ? Result.success("修改成功", null) : Result.fail("请检查该任务是否存在，或您的权限无法修改");

    }
}
