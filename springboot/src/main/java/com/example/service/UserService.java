package com.example.service;

import cn.hutool.core.util.ObjectUtil;
import com.example.common.RoleEnum;
import com.example.entity.Account;
import com.example.entity.Users;
import com.example.exception.CustomException;
import com.example.mapper.UserMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class UserService {

    @Resource
    private UserMapper userMapper;


    public void add(Users users) {
        Users dbusers = userMapper.selectByUsername(users.getUsername());
        if(dbusers != null){//已有同名账号，不允许插入
            throw new CustomException("账号已存在");
        }
        if(ObjectUtil.isEmpty(users.getName())){
            users.setName(users.getUsername());
        }
        users.setRole(RoleEnum.USER.name());
        userMapper.insert(users);
    }

    public Account login(Account account) {
        Account dbusers = userMapper.selectByUsername(account.getUsername());
        if(dbusers == null){
            //没有用户
            throw new CustomException("账号或密码错误");
        }
        //比较密码
        if(!account.getPassword().equals(dbusers.getPassword())){
            throw new CustomException("账号或密码错误");
        }
        return dbusers;
    }

    public void register(Account account) {
        Users users = new Users();
        users.setUsername(account.getUsername());
        users.setPassword(account.getPassword());
        this.add(users);
    }

    public void deleteById(Integer id) {
        userMapper.deleteById(id);
    }
    public void update(Users users) {
         userMapper.update(users);
    }

    public PageInfo<Users> selectPage(Integer pageNum, Integer pageSize, Users users) {
        PageHelper.startPage(pageNum,pageSize);
        List<Users> usersList = userMapper.selectAll(users);
        return PageInfo.of(usersList);
    }

}
