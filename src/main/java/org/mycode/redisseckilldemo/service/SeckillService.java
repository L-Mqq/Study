package org.mycode.redisseckilldemo.service;

import jakarta.annotation.Resource;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class SeckillService {

    @Resource
    private StringRedisTemplate stringRedisTemplate;

    private static final String LUA_SCRIPT =
                    "local stock = tonumber(redis.call('GET',KEYS[1]));\n" +
                    "    if(stock == nil) or (stock <= 0) then\n" +
                    "        return -1\n" +
                    "    end\n" +
                    "    return redis.call('DECR',KEYS[1]);";

    //准备脚本对象
    private static final DefaultRedisScript<Long> SECKILL_SCIPT;
    static {
        //创建脚本对象
        SECKILL_SCIPT = new DefaultRedisScript<>();
        //设置 Lua 内容
        SECKILL_SCIPT.setScriptText(LUA_SCRIPT);
        //设置返回值类型为 Long
        SECKILL_SCIPT.setResultType(Long.class);
    }

    public Long deductStock(String stockKey){
        return stringRedisTemplate.execute(
                SECKILL_SCIPT,
                Collections.singletonList(stockKey));
    }




}
