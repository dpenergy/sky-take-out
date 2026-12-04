package com.wudd.service;

import dto.DishSearchInfo;
import dto.Result;
import entity.Dish;

public interface DishService {
    Result queryDishList(DishSearchInfo dishSearchInfo);

    Result addDish(Dish dish);

    Result deleteDish(Integer id);

    Result updateDish(Dish dish);
}
