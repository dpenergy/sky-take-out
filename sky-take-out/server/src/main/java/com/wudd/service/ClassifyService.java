package com.wudd.service;

import dto.ClassifySearchInfo;
import dto.Result;
import entity.Classify;

public interface ClassifyService {
    Result addClassify(Classify classify);

    Result deleteClassify(Integer id);

    Result updateClassify(Classify classify);

    Result queryClassifyList(ClassifySearchInfo searchInfo);
}
