package org.example.telerswebmanagerment.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.example.telerswebmanagerment.pojo.Dept;
import org.example.telerswebmanagerment.pojo.Result;
import org.example.telerswebmanagerment.service.DeptService;
import org.example.telerswebmanagerment.service.impl.DeptServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RequestMapping("/depts")//一个完整的请求路径是类上的路径+方法上的路径
@RestController//响应给前端数据，该注解封装了ResponseBody，该注解可以响应给前端数据
public class DeptController {
    //public static final Logger log= LoggerFactory.getLogger(DeptController.class);
    @Autowired
    private DeptServiceImpl deptServiceImpl;

    @GetMapping
    public Result list(){
        log.debug("生成所有部门数据");
       List<Dept> deptList= deptServiceImpl.findAll();
        return Result.success(deptList);
    }

    @DeleteMapping//restful风格 前端请求方式为delete,//require的属性表示该参数可以不传递
    public Result delete(@RequestParam(value="id",required = false) Integer id){
       deptServiceImpl.deleteById(id);
       log.debug("id为{}被删除了",id);//用占位符方法记录日志
        return Result.success();
    }

    @PostMapping//新增部门
    //@RequestBody 注解表示用实体类接收响应体传递的数据，保证json格式键名与对象属性名保持一致
    public Result add(@RequestBody Dept dept){
        deptServiceImpl.add(dept);
        return Result.success();
    }

    //根据id查询部门
    @GetMapping("/{id}") //{id}是一个路径参数的占位符 @PathVariable是获取的路径参数，将其值赋值给后面的方法形参
    public Result selectById(@PathVariable("id")Integer id){
       org.example.telerswebmanagerment.pojo.Dept dept = deptServiceImpl.selectById(id);
        log.debug("id={}",id);
       return Result.success(dept);
    }

    @PutMapping
    public Result updateById(@RequestBody Dept dept){
        deptServiceImpl.update(dept);
        log.debug("修改了{}",dept.getName());
        return Result.success();
    }
}
