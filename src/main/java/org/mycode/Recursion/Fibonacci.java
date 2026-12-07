package org.mycode.Recursion;

import java.util.HashMap;
import java.util.Map;

public class Fibonacci {
    public int fibonacci(int n){
        //创建一个 map用来存储缓存
        Map<Integer,Integer> map = new HashMap<>();
        return fibonacci(map,n);
    }

    public int fibonacci(Map<Integer,Integer> map, int n){
        if (n == 0 || n == 1){
            return n;
        }

        //判断缓存中有没有这个数据
        if (map.containsKey(n)) {
            return map.get(n);
        }

        //使用同一个 map ，才能在里面查找之前的缓存
        int result =  fibonacci(map,n -1) + fibonacci(map,n -2);
        map.put(n,result);
        return result;
    }

    //0 1 1 2 3 5 8 13 21 34...
    public static void main(String[] args) {
        System.out.println("fibonacci");
        Fibonacci sort = new Fibonacci();
        System.out.println(sort.fibonacci(8));
    }
}
