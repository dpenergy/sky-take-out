package com.wudd.service.impl;

import com.wudd.mapper.DishMapper;
import com.wudd.service.DishService;
import dto.DishSearchInfo;
import dto.DishSearchResult;
import dto.Result;
import entity.Dish;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DishServiceImpl implements DishService {
    @Autowired
    private DishMapper dishMapper;

    @Override
    public Result queryDishList(DishSearchInfo dishSearchInfo) {
        dishSearchInfo.setStart((dishSearchInfo.getCurrentPage()-1) * dishSearchInfo.getPageSize());
        List<Dish> dishList = dishMapper.queryDishList(dishSearchInfo);

        int total = dishMapper.queryTotalCounts(dishSearchInfo);
        return Result.success(new DishSearchResult(dishList,total));
    }

    @Override
    public Result addDish(Dish dish) {
        if(null != dishMapper.queryDishByName(dish.getName())) {
            return Result.error("该菜品名称已被使用，换一个试试",null);
        }

        dish.setCreateTime(LocalDateTime.now());
        dish.setUpdateTime(LocalDateTime.now());

        dishMapper.addDish(dish);

        return Result.success("成功添加新菜品："+dish.getName(),null);
    }

    @Override
    public Result deleteDish(Integer id) {
        Dish dish = dishMapper.queryDishById(id);
        if(null == dish) {
            return Result.error("该用菜品已经被删除",null);
        }

        dishMapper.deleteDishById(id);

        return Result.success("已删除菜品："+dish.getName(),null);
    }

    @Override
    public Result updateDish(Dish dish) {
        Dish theDish = dishMapper.queryDishById(dish.getId());
        if(theDish == null) {
            return Result.error("该菜品已被删除",null);
        }

        if(!dish.getName().isEmpty()) { // 菜品名非空
            // 修改了菜品名，并且新菜品名已经存在
            if(!theDish.getName().equals(dish.getName()) && null != dishMapper.queryDishByName(dish.getName())) {
                return Result.error("该菜品名称已被使用，请换一个试试",null);
            }
        }

        dish.setUpdateTime(LocalDateTime.now());

        dishMapper.updateDish(dish);

        return Result.success("已经保存修改",null);
    }
}
