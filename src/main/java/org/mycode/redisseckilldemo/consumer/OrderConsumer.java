package org.mycode.redisseckilldemo.consumer;

import com.alibaba.fastjson2.JSON;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.mycode.redisseckilldemo.model.SeckillOrder;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Slf4j
@Component
public class OrderConsumer {

    public static final String ORDER_QUEUE = "seckill:orders";
    @Resource
    private StringRedisTemplate stringRedisTemplate;

    private volatile boolean running = true;

    private Thread work;

    @PostConstruct
    public void start(){
        work = new Thread(this::consumeLoop,"order-consumer");
        work.setDaemon(running);
        work.start();
    }



    public void consumeLoop(){
        while (running) {
            try {
                String orderJson = stringRedisTemplate.opsForList().rightPop(ORDER_QUEUE, 3, TimeUnit.SECONDS);
                if (orderJson != null) {
                    SeckillOrder seckillOrder = JSON.parseObject(orderJson, SeckillOrder.class);
                    proccessOder(seckillOrder);
                }
            } catch (Exception e) {
                log.error("订单取出失败...", e);
                sleepQuietly(1000);
            }
        }

        log.info("订单取出结束...");

    }


    public void proccessOder(SeckillOrder seckillOrder){
        log.info("订单处理中...");
        sleepQuietly(100);
        log.info("订单处理结束...");
    }


    private void sleepQuietly(long millis){
        try {
            Thread.sleep(millis);
        }catch (Exception e){
            Thread.currentThread().interrupt();
        }
    }

    @PreDestroy
    public void  stop(){
        running = false;
        if (work != null){
            work.interrupt();
        }
    }


}
