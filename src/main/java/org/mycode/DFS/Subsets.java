package org.mycode.DFS;

import java.util.*;
import java.util.List;

public class Subsets {

    public List<List<Integer>> subsets(int[] nums){

        List<List<Integer>> result = new ArrayList<>();

        if (nums == null || nums.length == 0){
            return result;
        }

        findSubsets(nums,0,new ArrayList<>(),result);

        return result;
    }

    private void findSubsets(int[] nums,int index,List<Integer> cur,List<List<Integer>> result){

        //递归出口 递归到最后一层时
        if (index == nums.length){
            result.add(new ArrayList<>(cur));
            return;
        }

        //不选
        findSubsets(nums,index + 1,cur,result);

        //选
        cur.add(nums[index]);
        findSubsets(nums,index + 1,cur,result);

        //递归之后回溯 就是要返回上一层 所以要把当前这个元素删除
        cur.remove(cur.size() - 1);
    }


    public static void main(String[] args) {
        System.out.println("subsets");


        Subsets solution = new Subsets();

        // 测试1：三个元素
        int[] nums1 = {1, 2, 3};

        // 测试2：两个元素
        int[] nums2 = {0, 1};

        // 测试3：单个元素
        int[] nums3 = {1};

        // 测试4：包含负数
        int[] nums4 = {-1, 0, 1};

        System.out.println("测试1：" + solution.subsets(nums1));
        System.out.println("测试2：" + solution.subsets(nums2));
        System.out.println("测试3：" + solution.subsets(nums3));
        System.out.println("测试4：" + solution.subsets(nums4));
    }
}
