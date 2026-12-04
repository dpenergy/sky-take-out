package com.wudd.mapper;

import dto.ClassifySearchInfo;
import entity.Classify;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ClassifyMapper {
    @Select("select * from classify where name = #{name}")
    Classify queryByName(String name);

    @Insert("insert into classify(name,status,type) values (#{name},#{status},#{type})")
    void addClassify(Classify classify);

    @Select("select * from classify where id = #{id}")
    Classify queryById(Integer id);

    @Delete("delete from classify where id = #{id}")
    void deleteById(Integer id);

    // 动态SQL有数据就修改数据对应的项
    void updateClassify(Classify classify);

    // 条件是动态的，所以要动态条件查询
    List<Classify> queryClassifyList(ClassifySearchInfo searchInfo);

    int queryTotalCounts(ClassifySearchInfo searchInfo);
}
