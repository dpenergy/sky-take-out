package com.wudd.service.impl;

import com.wudd.exception.normal.DuplicateException;
import com.wudd.exception.normal.InexistenceException;
import com.wudd.mapper.SetmealMapper;
import com.wudd.service.SetmealService;
import dto.CommonSearchResult;
import dto.SetmealSearchInfo;
import entity.Setmeal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SetmealServiceImpl implements SetmealService {
    @Autowired
    private SetmealMapper setmealMapper;

    @Override
    public CommonSearchResult<Setmeal> querySetmealList(SetmealSearchInfo setmealSearchInfo) {
        setmealSearchInfo.setStart((setmealSearchInfo.getCurrentPage()-1) * setmealSearchInfo.getPageSize());
        List<Setmeal> setmealList = setmealMapper.querySetmealList(setmealSearchInfo);

        int total = setmealMapper.queryTotalCounts(setmealSearchInfo);
        return new CommonSearchResult<>(setmealList,total);
    }

    @Override
    public void addSetmeal(Setmeal setmeal) {
        if(null != setmealMapper.querySetmealByName(setmeal.getName())) {
            throw new DuplicateException("该套餐名称已被使用，换一个试试");
        }

        setmeal.setCreateTime(LocalDateTime.now());
        setmeal.setUpdateTime(LocalDateTime.now());

        setmealMapper.addSetmeal(setmeal);
    }

    @Override
    public void deleteSetmeal(Integer id) {
        Setmeal setmeal = setmealMapper.querySetmealById(id);
        if(null == setmeal) {
            throw new InexistenceException("该套餐已经被删除");
        }

        setmealMapper.deleteSetmealById(id);
    }

    @Override
    public void updateSetmeal(Setmeal setmeal) {
        Setmeal theSetmeal = setmealMapper.querySetmealById(setmeal.getId());
        if(theSetmeal == null) {
            throw new InexistenceException("该套餐已经被删除");
        }

        if(!setmeal.getName().isEmpty()) { // 套餐名非空
            // 修改了套餐名，并且新套餐名已经存在
            if(!theSetmeal.getName().equals(setmeal.getName()) && null != setmealMapper.querySetmealByName(setmeal.getName())) {
                throw new DuplicateException("该套餐名称已被使用，请换一个试试");
            }
        }

        setmeal.setUpdateTime(LocalDateTime.now());

        setmealMapper.updateSetmeal(setmeal);
    }
}