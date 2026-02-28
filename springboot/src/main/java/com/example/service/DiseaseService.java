package com.example.service;

import com.example.entity.Disease;
import com.example.mapper.DiseaseMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
@Service
public class DiseaseService {

    @Resource
    private DiseaseMapper diseaseMapper;

    //list 查询的列表 total 查询的总数
    public PageInfo<Disease> selectPage(Integer pageNum,Integer pageSize,Disease disease){
        PageHelper.startPage(pageNum,pageSize);
        List<Disease> diseaseList = diseaseMapper.selectAll(disease);
        return PageInfo.of(diseaseList);
    }

    //新增数据
    public void add(Disease disease) {
        diseaseMapper.insert(disease);
    }

    public void updateById(Disease disease) {
        diseaseMapper.updateById(disease);
    }

    public void deleteById(Integer id) {
        diseaseMapper.deleteById(id);
    }
}
