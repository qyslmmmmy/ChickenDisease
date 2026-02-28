package com.example.mapper;

import com.example.entity.Disease;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

public interface DiseaseMapper {

    @Select("select * from disease where name like concat('%',#{name},'%') or decsr like concat('%',#{name},'%') order by id desc")//
    List<Disease> selectAll(Disease disease);

    @Insert("insert into disease(name,decsr,prevent)values(#{name},#{decsr},#{prevent})")
    void insert(Disease disease);

    @Update("update disease set name = #{name},decsr = #{decsr},prevent = #{prevent} where id = #{id}")
    void updateById(Disease disease);

    @Delete("delete from disease where id = #{id}")
    void deleteById(Integer id);

}
