package com.example.controller;

import cn.hutool.core.util.ObjectUtil;
import com.example.common.Result;
import com.example.common.RoleEnum;
import com.example.entity.Account;
import com.example.entity.Admin;
import com.example.service.AdminService;
import com.example.service.UserService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
//@RequestMapping("login")
public class WebController {

    @Resource
    private AdminService adminService;

    @Resource
    private UserService userService;

    /**
     * 默认请求接口
     */
    @GetMapping("/")
    public Result hello() {
        return Result.success();
    }

    /**
     * 登录接口
     */
    @PostMapping("login")
    public Result login(@RequestBody Account account){
        Account dbAccount;
        if(RoleEnum.ADMIN.name().equals(account.getRole()))
        {
            dbAccount = adminService.login(account);
        }else if(RoleEnum.USER.name().equals(account.getRole()))
        {
            dbAccount = userService.login(account);
        }else{
            return Result.error("角色错误");
        }

        return Result.success(dbAccount);
    }

    /**
     * 注册接口
     */
    @PostMapping("register")
    public Result register(@RequestBody Account account){
        if(ObjectUtil.isEmpty(account.getUsername())||ObjectUtil.isEmpty(account.getPassword())){
            return Result.error("账号和密码必须填写");
        }
        userService.register(account);
        return Result.success();
    }

}
