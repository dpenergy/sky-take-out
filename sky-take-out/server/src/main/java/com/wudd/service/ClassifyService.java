package com.wudd.service;

import dto.ClassifySearchInfo;
import dto.CommonSearchResult;
import entity.Classify;

public interface ClassifyService {
    void addClassify(Classify classify);

    void deleteClassify(Integer id);

    void updateClassify(Classify classify);

    CommonSearchResult<Classify> queryClassifyList(ClassifySearchInfo searchInfo);
}
