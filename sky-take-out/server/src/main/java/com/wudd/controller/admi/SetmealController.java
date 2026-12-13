package com.wudd.controller.admi;

import com.wudd.service.SetmealService;
import dto.Result;
import dto.SetmealSearchInfo;
import entity.Setmeal;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admi/setmeal")
@Slf4j
@CrossOrigin
@Tag(name="套餐相关")
public class SetmealController {
    @Autowired
    private SetmealService setmealService;

    @PostMapping
    @Operation(summary = "新增套餐")
    public Result addSetmeal(@RequestBody Setmeal setmeal) {
        log.info("新增套餐请求");
        setmealService.addSetmeal(setmeal);
        return Result.success("成功添加"+setmeal.getName());
    }

    @DeleteMapping
    @Operation(summary = "删除套餐")
    public Result deleteSetmeal(Integer id) {
        log.info("删除套餐请求");
        setmealService.deleteSetmeal(id);
        return Result.success("成功删除",null);
    }

    @PutMapping
    @Operation(summary = "修改套餐信息")
    public Result updateSetmeal(@RequestBody Setmeal setmeal) {
        log.info("修改套餐请求");
        setmealService.updateSetmeal(setmeal);
        return Result.success("已保存修改",null);
    }

    @GetMapping
    @Operation(summary = "查询套餐列表（分页查询）")
    public Result querySetmealList(SetmealSearchInfo setmealSearchInfo) {
        log.info("套餐列表查询请求");
        return Result.success(setmealService.querySetmealList(setmealSearchInfo));
    }

}