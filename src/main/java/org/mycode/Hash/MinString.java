package org.mycode.Hash;

import java.util.HashMap;
import java.util.Map;

public class MinString {

    public String minString(String s,String t){
        if (s == null || s.length() == 0 || t == null ||t.length() == 0){
            return "";
        }

        //采用左闭右开
        int start = 0;
        int right = 0;
        int curLeft = 0;
        Map<Character,Integer> need = new HashMap<>();
        Map<Character,Integer> window = new HashMap<>();

        //遍历要求的字符串 把他们都放进 hashmap里面
        for (int i = 0;i < t.length();i++){
            if (need.containsKey(t.charAt(i))){
                need.put(t.charAt(i),need.get(t.charAt(i)) + 1);
            }else {
                need.put(t.charAt(i),1);
            }
        }

        int minLength = Integer.MAX_VALUE;

        while (right < s.length()){

            //如果不符合要求的话 进行右移
            while (!isValid(need,window) && right < s.length()){
                    char c = s.charAt(right);
                    if (window.containsKey(c)){
                        window.put(c,window.get(c) + 1);
                    }else if (need.containsKey(c)){
                        window.put(c,1);
                    }
                    right++;
            }

            //扩大窗口结束之后没有满足条件
            if (!isValid(need,window)){
                break;
            }

            //只要当前窗口符合要求就进行左移
            while (isValid(need,window)){

                //更新长度 先判断长度 因为左移后有可能不满足条件了
                if (right - curLeft < minLength){
                    minLength = right - curLeft;
                    start = curLeft;
                }

                //满足要求要进行左移
                char c = s.charAt(curLeft);
                if (window.containsKey(c)){
                    window.put(c,window.get(c) - 1);
                }
                curLeft++;

            }

        }

        if (minLength == Integer.MAX_VALUE){
            return "";
        }

        return s.substring(start,start + minLength);
    }

    //文档思路  利用count来判断
    public String minStringTest(String s,String t){
        if (s == null || t == null || s.length() < t.length() ||s.length() == 0 ||t.length() == 0){
            return "";
        }

        Map<Character,Integer> need = new HashMap<>();
        for(int i= 0;i < t.length();i++){
            char c = t.charAt(i);
            if (need.containsKey(c)){
                need.put(c,need.get(c) + 1);
            }else {
                need.put(c,1);
            }

        }

        int left = 0;
        int minLeft = 0;
        int count = 0;
        int minLength = Integer.MAX_VALUE;
        Map<Character,Integer> windowMap = new HashMap<>();
        for (int i= 0;i < s.length();i++){
            //右移
           char right = s.charAt(i);
           if (need.containsKey(right)){
               //加到 windowmap里面
               windowMap.put(right,windowMap.getOrDefault(right,0) + 1);
               if (windowMap.get(right) <= need.get(right)){
                   count++;
               }
           }

           //左移 此时是有效的 就要去判断长度
            while (count == t.length()){

                if (i - left + 1 < minLength){
                    minLength = i - left + 1;
                    minLeft = left;
                }

                char leftString = s.charAt(left);
                if (need.containsKey(leftString)){
                    //把左边元素移出去
                    windowMap.put(leftString,windowMap.getOrDefault(leftString,0) - 1);

                    //移除左边之后不满足要求了
                    if (windowMap.get(leftString) < need.get(leftString)){
                        count--;
                    }
                }
                left++;
            }
        }

        if (minLength == Integer.MAX_VALUE){
            return "";
        }


        return s.substring(minLeft,minLeft + minLength);
    }

    //判断窗口是否符合要求
    private boolean isValid(Map<Character,Integer> need,Map<Character,Integer> window){
       for(char c:need.keySet()){
           if (window.getOrDefault(c,0) < need.get(c)){
               return false;
           }
       }

       return true;
    }

    //20261214
    //count++加入有效字符时才执行
    //长度的初始化 注意最大 or最小
    public String myMInString(String s,String t){
        if (s == null || s.length() == 0 || t == null || t.length() == 0 || t.length() > s.length()){
            return "";
        }

        //要求的数量
        Map<Character,Integer> need = new HashMap<>();
        for(int i = 0;i < t.length();i++){
            char c = t.charAt(i);
            if (need.containsKey(c)){
                need.put(c,need.get(c) + 1);
            }else {
                need.put(c,1);
            }
        }

        int left = 0;
        int curLeft = 0;
        int count = 0;
        int minLength = Integer.MAX_VALUE;
        Map<Character,Integer> window = new HashMap<>();
        for (int right = 0;right < s.length();right++){
            char c = s.charAt(right);
            if (need.containsKey(c) ){
               window.put(c, window.getOrDefault(c,0) + 1);
               if (window.get(c) <= need.get(c)){
                   count++;
               }
            }

            //窗口满足条件时 就要开始左移；
            while (count == t.length()){
                if (right - curLeft < minLength){
                    left = curLeft;
                    minLength = right - curLeft + 1;
                }


                char leftElem = s.charAt(curLeft);
                if (need.containsKey(leftElem)){
                    window.put(leftElem, window.get(leftElem) - 1);
                    if (window.get(leftElem) < need.get(leftElem)){
                        count--;
                    }
                }
                curLeft++;
            }

        }
        //遍历完之后没有找到
        if (minLength == Integer.MIN_VALUE){
            return "";
        }
        return s.substring(left,left + minLength);
    }

    public static void main(String[] args) {
        System.out.println("hello");
        MinString solution = new MinString();

        // 测试1：普通情况
        String s1 = "ADOBECODEBANC";
        String t1 = "ABC";

        System.out.println("测试1：" + solution.myMInString(s1, t1));
        // 预期：BANC


        // 测试2：完全匹配
        String s2 = "a";
        String t2 = "a";

        System.out.println("测试2：" + solution.myMInString(s2, t2));
        // 预期：a


        // 测试3：无法满足
        String s3 = "a";
        String t3 = "aa";

        System.out.println("测试3：" + solution.myMInString(s3, t3));
        // 预期：空字符串


        // 测试4：包含重复字符
        String s4 = "FFFGADOABBCODEBANC";
        String t4 = "AABC";

        System.out.println("测试4：" + solution.myMInString(s4, t4));
        // 预期：ADOABBC


        // 测试5：目标字符串比原字符串长
        String s5 = "AB";
        String t5 = "ABC";

        System.out.println("测试5：" + solution.myMInString(s5, t5));
        // 预期：空字符串
    }
}
