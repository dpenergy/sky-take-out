package com.wudd.controller.admi;

import com.wudd.service.ClassifyService;
import dto.ClassifySearchInfo;
import dto.Result;
import entity.Classify;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@RequestMapping("/admi/classify")
@CrossOrigin
@Tag(name="分类管理相关")
public class ClassifyController {
    @Autowired
    private ClassifyService classifyService;

    @PostMapping
    @Operation(summary = "新增分类")
    public Result addClassify(@RequestBody Classify classify) {
        log.info("新增分类请求");
        classifyService.addClassify(classify);
        return Result.success("成功添加："+classify.getName());
    }

    @DeleteMapping
    @Operation(summary = "删除分类")
    public Result deleteClassify(Integer id) {
        log.info("删除id={}分类请求",id);
        classifyService.deleteClassify(id);

        return Result.success("成功删除",null);
    }

    @PutMapping
    @Operation(summary = "修改分类信息")
    public Result updateClassify(@RequestBody Classify classify) {
        log.info("修改分类信息请求");
        classifyService.updateClassify(classify);
        return Result.success("已保存修改",null);
    }


    @GetMapping
    @Operation(summary = "查询分类列表")
    public Result queryClassifyList(ClassifySearchInfo searchInfo) {
        log.info("查询分类列表请求");
        return Result.success(classifyService.queryClassifyList(searchInfo));
    }
}
