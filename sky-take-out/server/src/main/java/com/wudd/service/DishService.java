package com.wudd.service;

import dto.CommonSearchResult;
import dto.DishSearchInfo;
import entity.Dish;

public interface DishService {
    CommonSearchResult<Dish> queryDishList(DishSearchInfo dishSearchInfo);

    Dish addDish(Dish dish);

    void deleteDish(Integer id);

    void updateDish(Dish dish);
}
