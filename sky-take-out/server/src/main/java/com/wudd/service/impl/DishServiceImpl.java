package com.wudd.service.impl;

import com.wudd.exception.normal.DuplicateException;
import com.wudd.exception.normal.InexistenceException;
import com.wudd.mapper.DishMapper;
import com.wudd.service.DishService;
import dto.CommonSearchResult;
import dto.DishSearchInfo;
import entity.Dish;
import org.apache.ibatis.annotations.CacheNamespace;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DishServiceImpl implements DishService {
    @Autowired
    private DishMapper dishMapper;

    @Override
    //@CachePut(cacheNames = "Dish",key="#dish.id")
    public Dish addDish(Dish dish) {
        if(null != dishMapper.queryDishByName(dish.getName())) {
            throw new DuplicateException("该菜品名称已被使用，换一个试试");
        }

        dish.setCreateTime(LocalDateTime.now());
        dish.setUpdateTime(LocalDateTime.now());

        dishMapper.addDish(dish);

        return dish;
    }

    @Override
    //@CacheEvict(cacheNames = "Dish",key="#id") // 删除指定id的缓存键
    public void deleteDish(Integer id) {
        Dish dish = dishMapper.queryDishById(id);
        if(null == dish) {
            throw new InexistenceException("该用菜品已经被删除");
        }

        dishMapper.deleteDishById(id);
    }

    @Override
    //@CacheEvict(cacheNames = "Dish",allEntries = true) // 删除所有Dish的相关缓存键
    public void updateDish(Dish dish) {
        Dish theDish = dishMapper.queryDishById(dish.getId());
        if(theDish == null) {
            throw new InexistenceException("该菜品已被删除");
        }

        if(!dish.getName().isEmpty()) { // 菜品名非空
            // 修改了菜品名，并且新菜品名已经存在
            if(!theDish.getName().equals(dish.getName()) && null != dishMapper.queryDishByName(dish.getName())) {
                throw new DuplicateException("该菜品名称已被使用，请换一个试试");
            }
        }

        dish.setUpdateTime(LocalDateTime.now());

        dishMapper.updateDish(dish);
    }

    @Override
    public CommonSearchResult<Dish> queryDishList(DishSearchInfo dishSearchInfo) {
        dishSearchInfo.setStart((dishSearchInfo.getCurrentPage()-1) * dishSearchInfo.getPageSize());
        List<Dish> dishList = dishMapper.queryDishList(dishSearchInfo);

        int total = dishMapper.queryTotalCounts(dishSearchInfo);
        return new CommonSearchResult<>(dishList,total);
    }
}
