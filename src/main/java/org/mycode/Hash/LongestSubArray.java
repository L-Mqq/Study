package org.mycode.Hash;

import java.util.*;

public class LongestSubArray {

    //[1,2,6,3,2,4,7] 最长不重复子串
    //时间复杂度 O(n)  空间复杂度 O(n)
    public int[] longestSubArray(int[] array){
        if (array == null || array.length == 0){
            return null;
        }

        Set<Integer> set = new HashSet<>();

        int maxLength = 0;
        int left = 0;
        int right = 0;
        int curleft = 0;
        for (int i = 0;i < array.length;i++){
            //判断是否重复
            while (set.contains(array[i])){
                set.remove(array[curleft]);
                curleft++;
            }

            //不重复加进去
            set.add(array[i]);

            //这样能保证在第一次 0>0不成立的情况，因为此时长度已经为 1了
            int curLength = i - curleft + 1;
            if (curLength > maxLength){
                left = curleft;
                right = i;
                maxLength = curLength;
            }
        }
        return Arrays.copyOfRange(array,left,right + 1);
    }

    //20261214
    public int[] myLongestSubArray(int[] array){
        if (array == null || array.length == 0){
            return array;
        }

        int start = 0;
        int end = 0;
        int curStart = 0;
        int maxLength = Integer.MIN_VALUE;
        Map<Integer,Integer> map = new HashMap<>();

        for (int i = 0;i < array.length;i++){
            while (map.containsValue(array[i])){
                map.remove(curStart);
                curStart++;
            }

            map.put(i,array[i]);
            int curLength = i - curStart + 1;
            if (curLength > maxLength){
                start = curStart;
                end = i;
                maxLength = curLength;
            }
        }

        return Arrays.copyOfRange(array,start,end + 1);
    }

    public static void main(String[] args) {
        System.out.println("longest sub array");
        LongestSubArray solution = new LongestSubArray();

        // 测试1：普通情况
        int[] arr1 = {1, 2, 3, 2, 4, 5};
        System.out.println(Arrays.toString(solution.myLongestSubArray(arr1)));

        // 测试2：全部重复
        int[] arr2 = {1, 1, 1, 1};
        System.out.println(Arrays.toString(solution.myLongestSubArray(arr2)));

        // 测试3：完全没有重复
        int[] arr3 = {1, 2, 3, 4, 5};
        System.out.println(Arrays.toString(solution.myLongestSubArray(arr3)));

        // 测试4：重复元素在开头
        int[] arr4 = {1, 2, 1, 3, 2, 4};
        System.out.println(Arrays.toString(solution.myLongestSubArray(arr4)));

        // 测试5：连续重复
        int[] arr5 = {2, 3, 4, 2, 2, 3, 5};
        System.out.println(Arrays.toString(solution.myLongestSubArray(arr5)));

        // 测试6：负数
        int[] arr6 = {-1, -2, -1, -3};
        System.out.println(Arrays.toString(solution.myLongestSubArray(arr6)));

        // 测试7：只有一个元素
        int[] arr7 = {7};
        System.out.println(Arrays.toString(solution.myLongestSubArray(arr7)));

        // 测试8：空数组
        int[] arr8 = {};
        System.out.println(Arrays.toString(solution.myLongestSubArray(arr8)));

        // 测试9：null
        int[] arr9 = null;
        System.out.println(Arrays.toString(solution.myLongestSubArray(arr9)));

        // 测试10：多个最长窗口
        int[] arr10 = {1, 2, 3, 1, 2, 3};
        System.out.println(Arrays.toString(solution.myLongestSubArray(arr10)));
    }
}
