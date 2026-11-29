package org.mycode.redisseckilldemo.controller;

import com.alibaba.fastjson2.JSON;
import jakarta.annotation.Resource;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.mycode.redisseckilldemo.common.*;
import org.mycode.redisseckilldemo.model.SeckillOrder;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import static org.mycode.redisseckilldemo.common.RedisKeyConstants.*;

@Slf4j
@RestController
@RequestMapping("/seckill")
public class seckillController {

    @Resource
    private StringRedisTemplate stringRedisTemplate;
    private RedisKeyConstants redisKeyConstants;

    //管理员接口 初始化库存
    @PostMapping("/init")
    public String initStock(@RequestParam Integer stock,@RequestParam Long productId){
        stringRedisTemplate.opsForValue().set(stockKey(productId) , String.valueOf(stock));
        return "库存初始化为"+stock;
    }
    
    //获取库存
    @GetMapping("/stock")
    public String getStock(@RequestParam Long productId){
        String stock =  stringRedisTemplate.opsForValue().get(stockKey(productId));
        return stock;
    }

    //用户秒杀
    @PostMapping("/kill")
    public Map<String,Object> seckill(@RequestParam Long userId,@RequestParam Long productId){
        //创建hashmap 用于存放结果   `success`、`message`、`userId`
        Map<String,Object> result = new HashMap<>();



        //普通的 “是／否 ”变量用 boolean 就够了；接收可能为 null 的返回值时，用 Boolean 并处理判空。
        //限流 五秒内只能点一次。
        Boolean pass = stringRedisTemplate.opsForValue().setIfAbsent(rateKey(productId,userId),"1",5, TimeUnit.SECONDS);
        if (!Boolean.TRUE.equals(pass)){
            result.put("success",false);
            result.put("message","您的操作过于频繁，请稍后再试");
            return result;
        }


        //问题：
        /*第一次检查：“你没买过，可以买。”
        但还没来得及把他记录为 “已购买 ”，程序卡住了。
        五秒后，第二次请求进来，检查时还是 “没买过 ”，也允许购买。
        两个请求随后都继续下单，一个用户就买了两次。*/

        //一人一单 判断集合中有没有这个用户
        if (Boolean.TRUE.equals(stringRedisTemplate.opsForSet().isMember(boughtSet(productId),String.valueOf(userId)))){
            result.put("success",false);
            result.put("message","您已参与过本次秒杀，不能重复下单");
            return result;
        }



        try {
            //扣减库存 再去判断库存够不够
            Long stock = stringRedisTemplate.opsForValue().decrement(stockKey(productId));

            //检查库存 null？<0?
            if (stock == null){
                result.put("success",false);
                result.put("message","抢购失败");
                result.put("userId",userId);
                throw new IllegalArgumentException("无法获取库存");

            }
            if (stock < 0){
                stringRedisTemplate.opsForValue().increment(stockKey(productId));
                result.put("success",false);
                result.put("message","抢购失败");
                result.put("userId",userId);
            }


            //成功则入队
            if (stock >= 0){

                //把用户添加到集合里面
                stringRedisTemplate.opsForSet().add(boughtSet(productId),String.valueOf(userId));


                //把订单入队
                SeckillOrder seckillOrder = new SeckillOrder(userId,productId,System.currentTimeMillis());
                stringRedisTemplate.opsForList().leftPush(ORDER_QUEUE, JSON.toJSONString(seckillOrder));

                result.put("success",true);
                result.put("message","抢购成功，等待订单处理");
                result.put("userId",userId);
            }
        }catch (Exception e){
            log.error("系统内部错误",e);
            result.put("success",false);
            result.put("message","系统内部错误，请稍后重试...");
        }

        //返回结果
        return result;
    }
}
