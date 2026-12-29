package com.example.todo.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.todo.entity.Todo;
import com.example.todo.mapper.TodoMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

@Service

public class TodoService {
    @Resource
    private TodoMapper todoMapper;
    //find do
    public List<Todo> list(Integer userId, Integer status, Integer categoryId) {
        QueryWrapper<Todo> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId);
        if (status != null) {
            wrapper.eq("status", status);
        }
        if (categoryId != null) {
            wrapper.eq("category_id", categoryId);
        }
        wrapper.orderByAsc("status").orderByDesc("create_time");
        return todoMapper.selectList(wrapper);
    }


    //add do
    public void add(Todo todo){
        todo.setStatus(0);
        todo.setCreateTime(LocalDateTime.now());
        todoMapper.insert(todo);
    }

    //alter do
    public boolean update(Todo todo, Integer userId){
        Todo old = todoMapper.selectById(todo.getId());
       if(old == null || !old.getUserId().equals(userId)){
           return false;
       } // not this user or have not the user
       if(todo.getTitle() != null && !todo.getTitle().isBlank()){
           old.setTitle(todo.getTitle());
       }
       if(todo.getStatus()!=null){
           old.setStatus(todo.getStatus());
       }
       if(todo.getCategoryId()!=null){
           old.setCategoryId(todo.getCategoryId());
       }

       todoMapper.updateById(old);
       return true;
    }

    //del do
    public boolean delete(Integer id, Integer userId){
        Todo old = todoMapper.selectById(id);
        if(old == null || !old.getUserId().equals(userId)){
            return false;
        }
        todoMapper.deleteById(id);
        return true;
    }


}
