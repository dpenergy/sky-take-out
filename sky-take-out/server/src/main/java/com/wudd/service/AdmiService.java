package com.wudd.service;

import dto.*;
import entity.Admi;

public interface AdmiService {
    LoginInfo login(LoginInfo loginInfo);

    CommonSearchResult<Admi> queryAdmiList(AdmiSearchInfo admiSearchInfo);

    // 这里本来是void就可以了，如果需要添加Spring Cache缓存，就可以将admi对象返回
    void addAdmi(Admi admi);

    void deleteAdmi(Integer id);

    void updateAdmi(Admi admi);
}
