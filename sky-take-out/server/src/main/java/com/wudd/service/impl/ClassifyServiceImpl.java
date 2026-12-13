package com.wudd.service.impl;

import com.wudd.exception.normal.DuplicateException;
import com.wudd.exception.normal.InexistenceException;
import com.wudd.mapper.ClassifyMapper;
import com.wudd.service.ClassifyService;
import dto.ClassifySearchInfo;
import dto.CommonSearchResult;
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
    public void addClassify(Classify classify) {
        if(null != classifyMapper.queryByName(classify.getName())) {
            throw new DuplicateException("该分类已经存在");
        }

        classifyMapper.addClassify(classify);
    }

    @Override
    public void deleteClassify(Integer id) {
        Classify classify = classifyMapper.queryById(id);

        if(classify == null) {
            throw new InexistenceException("该分类并不存在!");
        }

        classifyMapper.deleteById(id);
    }

    @Override
    public void updateClassify(Classify classify) {
        // 并发操作，网络延迟，以及伪造请求，可能导致前端展示的数据和真实的数据不一样，所以要写兜底判断
        Classify theClassify = classifyMapper.queryById(classify.getId());
        if(theClassify == null) {
            throw new InexistenceException("该分类已经不存在");
        }

        if(!classify.getName().equals(theClassify.getName())) {
            if(null != classifyMapper.queryByName(classify.getName())) { // 查新分类名称是否存在
                throw new DuplicateException("该分类名称已经存在");
            }
        }

        classify.setUpdateTime(LocalDateTime.now());
        classifyMapper.updateClassify(classify);
    }

    @Override
    public CommonSearchResult<Classify> queryClassifyList(ClassifySearchInfo searchInfo) {
        searchInfo.setStart((searchInfo.getCurrentPage()-1)*searchInfo.getPageSize());
        int total = classifyMapper.queryTotalCounts(searchInfo);
        List<Classify> classifyList = classifyMapper.queryClassifyList(searchInfo);

        return new CommonSearchResult<>(classifyList,total);
    }
}
