package com.wudd.service.impl;

import com.wudd.mapper.ClassifyMapper;
import com.wudd.service.ClassifyService;
import dto.ClassifySearchInfo;
import dto.ClassifySearchResult;
import dto.Result;
import entity.Classify;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

import java.time.LocalDateTime;

@Service
public class ClassifyServiceImpl implements ClassifyService {
    @Autowired
    private ClassifyMapper classifyMapper;

    @Override
    public Result addClassify(Classify classify) {
        if(null != classifyMapper.queryByName(classify.getName())) {
            return Result.error("该分类已经存在",null);
        }

        classifyMapper.addClassify(classify);

        return Result.success("已成功添加"+classify.getName(),null);
    }

    @Override
    public Result deleteClassify(Integer id) {
        Classify classify = classifyMapper.queryById(id);

        if(classify == null) {
            return Result.error("该分类并不存在",null);
        }

        classifyMapper.deleteById(id);

        return Result.success("已成功删除分类："+classify.getName(),null);
    }

    @Override
    public Result updateClassify(Classify classify) {
        // 并发操作，网络延迟，以及伪造请求，可能导致前端展示的数据和真实的数据不一样，所以要写兜底判断
        Classify theClassify = classifyMapper.queryById(classify.getId());
        if(theClassify == null) {
            return Result.error("该分类已经不存在",null);
        }

        if(!classify.getName().equals(theClassify.getName())) {
            if(null != classifyMapper.queryByName(classify.getName())) { // 查新分类名称是否存在
                return Result.error("该分类名称已经存在",null);
            }
        }

        classify.setUpdateTime(LocalDateTime.now());
        classifyMapper.updateClassify(classify);

        return Result.success("已保存修改",null);
    }

    @Override
    public Result queryClassifyList(ClassifySearchInfo searchInfo) {
        searchInfo.setStart((searchInfo.getCurrentPage()-1)*searchInfo.getPageSize());
        int total = classifyMapper.queryTotalCounts(searchInfo);
        List<Classify> classifyList = classifyMapper.queryClassifyList(searchInfo);

        return Result.success(new ClassifySearchResult(total,classifyList));
    }
}
