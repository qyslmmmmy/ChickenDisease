package com.example.mapper;

import com.example.entity.Users;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

public interface UserMapper {

    @Select("select * from user where username like concat('%',#{username},'%')")
    Users selectByUsername(String username);


    @Insert("insert into user (username,password,name,phone,email,sex,birth,avatar,role)"+
    "values (#{username},#{password},#{name},#{phone},#{email},#{sex},#{birth},#{avatar},#{role})")
    void insert(Users users);

    @Delete("delete from user where id=#{id}")
    void deleteById(Integer id);

    @Update("update user set username = #{username},password = #{password},name = #{name},phone = #{phone}," +
            "email = #{email},sex = #{sex},birth = #{birth},avatar = #{avatar} where id = #{id}")
    void update(Users users);

    @Select("select * from user where username like concat('%' , #{username} , '%') and name like concat('%' , #{name} , '%') order by id desc" )
    List<Users> selectAll(Users users);
}

