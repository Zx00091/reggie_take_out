package com.itheima.reggie.common;


import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.sql.SQLIntegrityConstraintViolationException;

@Slf4j
@ControllerAdvice(annotations = {RestController.class, Controller.class})
@ResponseBody
public class GlobalExceptionHandler {

    @ExceptionHandler(SQLIntegrityConstraintViolationException.class)
    public R<String> exceptionHandler(SQLIntegrityConstraintViolationException ex) {
        log.error(ex.getMessage());

        String msg = ex.getMessage();

        if (msg.contains("Duplicate entry")) {

            // 取出重复的值
            String value = msg.split(" ")[2].replace("'", "");

            // 分类（菜品分类 / 套餐分类）
            if (msg.contains("category")) {
                return R.error("分类【" + value + "】已存在");
            }


            // 员工 / 用户名
            if (msg.contains("employee")) {
                return R.error("用户名【" + value + "】已存在");
            }

            // 兜底
            return R.error("【" + value + "】已存在");
        }

        return R.error("未知错误");
    }
    @ExceptionHandler(CustomException.class)
    public R<String> customExceptionHandler(CustomException ex) {
        return R.error(ex.getMessage());
    }
}