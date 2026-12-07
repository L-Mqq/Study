package org.mycode.Hash;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {

    //时间复杂度 O(n)  空间复杂度O(n) 最坏情况就是没有找到元素，把 n个元素都放进去了哈希表
    //哈希表 key放的是数组里面的值 value放的是下标
    public int[] twoSum(int[] array,int target){
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int i= 0; i < array.length;i++){
            if (map.containsKey(target - array[i])){
                return new int[]{map.get(target - array[i]),i};
            }else {
                map.put(array[i],i);
            }
        }
        return null;
    }


    public static void main(String[] args) {
        System.out.println("two sum");
        TwoSum twoSum = new TwoSum();


        // 测试1：普通情况
        System.out.println(Arrays.toString(
                twoSum.twoSum(new int[]{2, 7, 11, 15}, 9)));

        // 测试2：答案在数组中间
        System.out.println(Arrays.toString(
                twoSum.twoSum(new int[]{3, 2, 4}, 6)));

        // 测试3：存在重复元素
        System.out.println(Arrays.toString(
                twoSum.twoSum(new int[]{3, 3}, 6)));

        // 测试4：负数
        System.out.println(Arrays.toString(
                twoSum.twoSum(new int[]{-3, 4, 3, 90}, 0)));

        // 测试5：包含零
        System.out.println(Arrays.toString(
                twoSum.twoSum(new int[]{0, 4, 3, 0}, 0)));

        // 测试6：负数与负数
        System.out.println(Arrays.toString(
                twoSum.twoSum(new int[]{-5, -2, -3, 7}, -8)));

        // 测试7：答案位于数组两端
        System.out.println(Arrays.toString(
                twoSum.twoSum(new int[]{1, 5, 8, 12}, 13)));

        // 测试8：较大的数字
        System.out.println(Arrays.toString(
                twoSum.twoSum(new int[]{100, 200, 300, 400}, 700)));

        // 测试9：答案需要使用最后两个元素
        System.out.println(Arrays.toString(
                twoSum.twoSum(new int[]{1, 2, 3, 4, 5}, 9)));

        // 测试10：多个相同数字
        System.out.println(Arrays.toString(
                twoSum.twoSum(new int[]{1, 1, 1, 2, 3}, 4)));
    }
}
