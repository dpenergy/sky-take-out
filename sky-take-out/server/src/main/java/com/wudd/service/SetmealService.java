package com.wudd.service;

import dto.CommonSearchResult;
import dto.SetmealSearchInfo;
import entity.Setmeal;

public interface SetmealService {
    CommonSearchResult<Setmeal> querySetmealList(SetmealSearchInfo setmealSearchInfo);

    void addSetmeal(Setmeal setmeal);

    void deleteSetmeal(Integer id);

    void updateSetmeal(Setmeal setmeal);
}