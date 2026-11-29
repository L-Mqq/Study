package org.mycode.redisseckilldemo.service;

import jakarta.annotation.Resource;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class SeckillService {

    @Resource
    private StringRedisTemplate stringRedisTemplate;

    //  keys: stockKey,boughtSet,ORDER_QUEUE
    //  argv: userId,OrderJson
    private static final String LUA_SCRIPT =
                    //检查是否已购  已购则返回-2
                    "if(redis.call('SISMEMBER',KEYS[2],ARGV[1])) == 1 then\n"+
                    "        return -2\n" +
                    "    end\n" +
                    //检查库存 扣减库存  售罄返回-1
                    "local stock = tonumber(redis.call('GET',KEYS[1]));\n" +
                    "    if(stock == nil) or (stock <= 0) then\n" +
                    "        return -1\n" +
                    "    end\n" +
                    "local remaining = redis.call('DECR',KEYS[1]);\n"+
                    //标记已购
                    "redis.call('SADD',KEYS[2],ARGV[1])\n"+
                    //订单用户入队
                    "redis.call('LPUSH',KEYS[3],ARGV[2])\n"+
                    //返回库存
                    "return remaining\n";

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

    public Long deductStock(String stockKey,String boughtSet,String ORDER_QUEUE,Long userId,String orderJson){
        return stringRedisTemplate.execute(
                SECKILL_SCIPT,
                List.of(stockKey, boughtSet, ORDER_QUEUE),
                String.valueOf(userId),
                orderJson);

    }




}
