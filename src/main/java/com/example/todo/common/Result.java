package com.example.todo.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
public class Result {
    private Integer code;//ps:200成功400失败
    private String msg;
    private Object data;

    public static Result success(String msg,Object data){
        return new Result(200,msg,data);
    }
    public static Result fail(String msg){
        return new Result(400, msg, null);
    }
}
