package com.wudd.controller.admi;

import com.wudd.service.DishService;
import dto.DishSearchInfo;
import dto.Result;
import entity.Dish;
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
    public Result addDish(@RequestBody Dish dish) {
        log.info("新增菜品请求");
        return dishService.addDish(dish);
    }

    @DeleteMapping
    public Result deleteDish(Integer id) {
        log.info("删除菜品请求");
        return dishService.deleteDish(id);
    }

    @PutMapping
    public Result updateDish(@RequestBody Dish dish) {
        System.out.println(dish);
        log.info("修改菜品请求");
        return dishService.updateDish(dish);
    }

    @GetMapping
    public Result queryDishList(DishSearchInfo dishSearchInfo) {
        log.info("菜品列表查询请求");
        return dishService.queryDishList(dishSearchInfo);
    }

}
