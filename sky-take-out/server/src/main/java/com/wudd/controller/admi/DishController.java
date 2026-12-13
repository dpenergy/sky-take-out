package com.wudd.controller.admi;

import com.wudd.service.DishService;
import dto.DishSearchInfo;
import dto.Result;
import entity.Dish;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admi/dish")
@Slf4j
@CrossOrigin
@Tag(name="菜品管理相关")
public class DishController {
    @Autowired
    private DishService dishService;

    @PostMapping
    @Operation(summary = "新增菜品")
    public Result addDish(@RequestBody Dish dish) {
        log.info("新增菜品请求");
        dishService.addDish(dish);
        return Result.success("成功添加"+dish.getName(),null);
    }

    @DeleteMapping
    @Operation(summary = "删除菜品")
    public Result deleteDish(Integer id) {
        log.info("删除菜品请求");
        dishService.deleteDish(id);
        return Result.success("成功删除",null);
    }

    @PutMapping
    @Operation(summary = "修改菜品信息")
    public Result updateDish(@RequestBody Dish dish) {
        log.info("修改菜品请求");
        dishService.updateDish(dish);
        return Result.success("已保存修改",null);
    }

    @GetMapping
    @Operation(summary = "查询菜品列表（分页查询）")
    public Result queryDishList(DishSearchInfo dishSearchInfo) {
        log.info("菜品列表查询请求");
        return Result.success(dishService.queryDishList(dishSearchInfo));
    }

}
