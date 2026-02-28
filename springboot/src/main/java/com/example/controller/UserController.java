package com.example.controller;

import com.example.common.Result;
import com.example.entity.Users;
import com.example.service.UserService;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;


@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
    UserService userService;

    /*
    增
     */
    @PostMapping("/add")
    public Result add(@RequestBody Users users){
        userService.add(users);
        return Result.success();
    }
    /*
    删
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id){
        userService.deleteById(id);
        return Result.success();
    }
    /*
    改
     */
    @PutMapping("/update")
    public Result update(@RequestBody Users users){
        userService.update(users);
        return Result.success();
    }
    /*
    查
     */
    @GetMapping("/selectPage")
    public Result selectPage(@RequestParam(defaultValue = "1") Integer pageNum,//当前页码
                             @RequestParam(defaultValue = "10") Integer pageSize,//每页条数
                             Users users){
        PageInfo<Users> pageInfo = userService.selectPage(pageNum,pageSize,users);
        return Result.success(pageInfo);
    }

}
