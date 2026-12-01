package com.wudd.controller.admi;

import dto.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.web.bind.annotation.*;


@RestController("admiShopController")
@RequestMapping("/admi/shop")
@CrossOrigin
@Slf4j
@Tag(name="店铺相关")
public class ShopController {
    public static String key = "SHOP_STATUS";
    // 由于设置Redis的操作都比较直接，所以这里就不用service层dao层了，直接在controller层处理完redis相关命令

    @Autowired
    private RedisTemplate<String,Object> redisTemplate;

    @GetMapping("/status")
    @Operation(summary = "获取店铺状态")
    public Result queryStatus() {
        log.info("查询店铺状态");
        ValueOperations<String, Object> valueOperations = redisTemplate.opsForValue();
        return Result.success(valueOperations.get(key));
    }

    @PutMapping("/status")
    @Operation(summary = "修改店铺状态：1-营业中/0-打样中")
    public Result changeStatus(Integer status){
        log.info("修改店铺状态为："+(status == 1 ? "营业中":"打样中"));

        ValueOperations<String,Object> valueOperations = redisTemplate.opsForValue();
        valueOperations.set(key,status);

        return Result.success("店铺状态修成功",null);
    }
}
