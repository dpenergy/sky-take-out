package com.wudd.mapper;

import dto.DishSearchInfo;
import entity.Dish;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DishMapper {

    List<Dish> queryDishList(DishSearchInfo dishSearchInfo);

    int queryTotalCounts(DishSearchInfo dishSearchInfo);

    @Select("select * from dish where name = #{name}")
    Dish queryDishByName(String name);

    @Insert("insert into dish(name,price) values (#{name},#{price})")
    // Mybatis的主键回填功能
    @Options(useGeneratedKeys = true,keyProperty = "id")
    void addDish(Dish dish);

    @Select("select * from dish where id = #{id}")
    Dish queryDishById(Integer id);

    @Delete("delete from dish where id = #{id}")
    void deleteDishById(Integer id);

    void updateDish(Dish dish);
}
