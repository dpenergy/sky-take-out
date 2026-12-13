package com.wudd.mapper;

import dto.SetmealSearchInfo;
import entity.Setmeal;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SetmealMapper {

    List<Setmeal> querySetmealList(SetmealSearchInfo setmealSearchInfo);

    int queryTotalCounts(SetmealSearchInfo setmealSearchInfo);

    @Select("select * from setmeal where name = #{name}")
    Setmeal querySetmealByName(String name);

    @Insert("insert into setmeal(name,price) values (#{name},#{price})")
    void addSetmeal(Setmeal setmeal);

    @Select("select * from setmeal where id = #{id}")
    Setmeal querySetmealById(Integer id);

    @Delete("delete from setmeal where id = #{id}")
    void deleteSetmealById(Integer id);

    void updateSetmeal(Setmeal setmeal);
}