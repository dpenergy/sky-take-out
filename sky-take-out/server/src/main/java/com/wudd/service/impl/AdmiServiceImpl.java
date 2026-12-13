package com.wudd.service.impl;

import com.wudd.exception.normal.*;
import com.wudd.mapper.AdmiMapper;
import com.wudd.service.AdmiService;
import com.wudd.util.JwtUtils;
import dto.AdmiSearchInfo;
import dto.CommonSearchResult;
import dto.LoginInfo;
import entity.Admi;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AdmiServiceImpl implements AdmiService {
    @Autowired
    private AdmiMapper admiMapper;

    @Override
    public LoginInfo login(LoginInfo loginInfo) {
        // 通过用户名查询管理员账户
        Admi admi = admiMapper.queryByUsername(loginInfo.getUsername());
        if(admi == null){
            // 这个地方应该抛出异常，然后再让全局异常处理器来处理
            //return Result.error("该用户不存在",null);
            throw new UsernameException("该用户不存在");
        }

        if(admi.getStatus() == 0) {
            // 抛出异常，进入全局异常处理器
            throw new ForbiddenException("当前账户已被禁用，请联系管理员开启");
        }

        // 比较密码
        if(admi.getPassword().equals(loginInfo.getPassword())){
            String token = JwtUtils.generateToken(admi.getId(),admi.getName());
            loginInfo.setToken(token);
            loginInfo.setName(admi.getName());
            return loginInfo;
        } else {
            throw new PasswordException("密码错误");
        }
    }

    @Override
    public CommonSearchResult<Admi> queryAdmiList(AdmiSearchInfo admiSearchInfo) {
        int start = admiSearchInfo.getPageSize() * (admiSearchInfo.getCurrentPage() -1);
        admiSearchInfo.setStart(start);

        List<Admi> admiList = admiMapper.queryAdmiList(admiSearchInfo);
        Integer total = admiMapper.admiTotalCounts();

        //return new AdmiSearchResult(admiList,total);
        return new CommonSearchResult<>(admiList, total);
    }

    @Override
    public void addAdmi(Admi admi) { // name,username,phoneNumber,birthday,剩下的字段都能自己生成
        // 检查用户名有没有重复
        if(admiMapper.queryByUsername(admi.getUsername()) != null) {
            throw new DuplicateException("该用户名已经存在！换一个试试");
        }

        admiMapper.addAdmi(admi);
    }

    @Override
    public void deleteAdmi(Integer id) {
        if(null == admiMapper.queryById(id)) {
            throw new InexistenceException("不存在该管理员");
        }

        admiMapper.deleteById(id);
    }

    @Override
    public void updateAdmi(Admi admi) {
        admiMapper.updateAdmi(admi);
    }
}
