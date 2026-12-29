package com.example.todo.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.example.todo.entity.Category;
import com.example.todo.entity.Todo;
import com.example.todo.mapper.CategoryMapper;
import com.example.todo.mapper.TodoMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class CategoryService {
    @Resource
    CategoryMapper categoryMapper;
    @Resource
    TodoMapper todoMapper;

    public List<Category> list(Integer userId){
        QueryWrapper<Category> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId).orderByAsc("id");
        return categoryMapper.selectList(wrapper);
    }

    public boolean add(String name, Integer userId){
        QueryWrapper<Category> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId).eq("name", name);
        if(categoryMapper.selectCount(wrapper)>0){
            return false;
        }
        Category category = new Category();
        category.setUserId(userId);
        category.setName(name);
        categoryMapper.insert(category);
        return true;
    }

    public boolean delete(Integer id, Integer userId){
        Category old = categoryMapper.selectById(id);
        if(old == null ||!old.getUserId().equals(userId)){
            return false;
        }
        UpdateWrapper<Todo> update = new UpdateWrapper<>();
        update.eq("user_id", userId).eq("category_id", id).set("category_id",null);
        todoMapper.update(null,update);
        categoryMapper.deleteById(id);
        return true;
    }
    public boolean exists(Integer id, Integer userId){
        Category c =  categoryMapper.selectById(id);
        return  c != null && c.getUserId().equals(userId);
    }
}
