package org.mycode.DFS;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SubsetsWithDuplicates {

    public List<List<Integer>> subSetsWithDuplicates(int[] nums){

        List<List<Integer>> result = new ArrayList<>();

        if (nums == null || nums.length == 0){
            return result;
        }

        Arrays.sort(nums);
        findSubsetsWithDup(nums,result,0,new ArrayList<>(),false);

        return result;
    }

    private void findSubsetsWithDup(int[] nums,List<List<Integer>> result,int index,List<Integer> cur,boolean preSelected){
        if (index == nums.length){
            result.add(new ArrayList<>(cur));
            return;
        }


        //不选
        // 这里的最后一个参数 就是前一个有没有选的意思
        findSubsetsWithDup(nums,result,index + 1,cur,false);

        //可以不选
        // 比如 1223 第二个2的时候可以直接选择不选的 如果要选的话就要先进行判断
        //只对选进行限制
        if (!preSelected && index > 0 && nums[index - 1] == nums[index]){
            return;
        }


        //选
        cur.add(nums[index]);
        findSubsetsWithDup(nums,result,index + 1,cur,true);

        cur.remove(cur.size() - 1);
    }

    public static void main(String[] args) {
        System.out.println("subsets with duplicates");

        SubsetsWithDuplicates solution = new SubsetsWithDuplicates();

        // 测试1：存在重复元素
        int[] nums1 = {1, 2, 2};

        // 测试2：全部元素相同
        int[] nums2 = {2, 2, 2};

        // 测试3：没有重复元素
        int[] nums3 = {1, 2, 3};

        // 测试4：重复元素不相邻
        int[] nums4 = {2, 1, 2};

        // 测试5：存在多组重复元素
        int[] nums5 = {1, 1, 2, 2};

        // 测试6：单个元素
        int[] nums6 = {0};

        System.out.println("测试1：" + solution.subSetsWithDuplicates(nums1));
        System.out.println("测试2：" + solution.subSetsWithDuplicates(nums2));
        System.out.println("测试3：" + solution.subSetsWithDuplicates(nums3));
        System.out.println("测试4：" + solution.subSetsWithDuplicates(nums4));
        System.out.println("测试5：" + solution.subSetsWithDuplicates(nums5));
        System.out.println("测试6：" + solution.subSetsWithDuplicates(nums6));
    }
}
