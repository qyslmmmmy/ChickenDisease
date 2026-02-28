package com.example.controller;

import com.example.common.Result;
import com.example.entity.Disease;
import com.example.service.DiseaseService;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController//标注接口
@RequestMapping("/course")//一级路径
public class DiseaseController {

    @Resource
    private DiseaseService diseaseService;
    @GetMapping("/selectPage")
    public Result selectPage(@RequestParam(defaultValue = "3") Integer pageNum,
                             @RequestParam(defaultValue = "5") Integer pageSize,
                             Disease disease){
        PageInfo<Disease> diseasePageInfo = diseaseService.selectPage(pageNum, pageSize,disease);

        return Result.success(diseasePageInfo);
    }

    @PostMapping("/add")
    public Result add(@RequestBody Disease disease){
        diseaseService.add(disease);
        return Result.success();
    }

    @PutMapping("/update")
    public Result update(@RequestBody Disease disease){
        diseaseService.updateById(disease);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id){
        diseaseService.deleteById(id);
        return Result.success();
    }

}
