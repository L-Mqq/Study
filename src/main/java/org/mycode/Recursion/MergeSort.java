package org.mycode.Recursion;

import java.util.Arrays;
import java.util.Map;

public class MergeSort {
    public int[] mergeSort(int[] array){
        if (array == null || array.length == 0){
            return array;
        }

        int[] helper = new int[array.length];
        mergeSort(array,helper,0,array.length - 1);
        return array;
    }

    //对两边进行递归
    private void mergeSort(int[] array,int[] helper,int left,int right){
        if (left >= right){
            return;
        }
        //找中点 分区进行排序
        int mid = left + (right - left) / 2;
        //左边进行递归排序
        mergeSort(array,helper,left,mid);
        //右边进行递归排序
        mergeSort(array,helper,mid + 1,right);
        //对两边进行合并
        merge(array,helper,left,mid,right);
    }

    //合并两个序列
    private void merge(int[] array,int[] helper,int left,int mid,int right){
        for (int i = left;i <= right;i++){
            helper[i] = array[i];
        }

        //比较合并两个序列
        int i = left;
        int j = mid + 1;
        int index = left;
        while (i <= mid && j <= right){
            if (helper[i] <= helper[j]){
                array[index] = helper[i];
                i++;
            }else {
                array[index] = helper[j];
                j++;
            }
            index++;
        }

        while (i <= mid){
            array[index] = helper[i];
            i++;
            index++;
        }
        while (j <= right){
            array[index] = helper[j];
            j++;
            index++;
        }
    }

    public static void main(String[] args) {
        System.out.println("merge sort");
        MergeSort mergeSort = new MergeSort();

        // 测试1：普通数组
        int[] arr1 = {5, 2, 8, 1, 9, 3};
        mergeSort.mergeSort(arr1);
        System.out.println(Arrays.toString(arr1));

        // 测试2：奇数个元素
        int[] arr2 = {7, 3, 9, 1, 5};
        mergeSort.mergeSort(arr2);
        System.out.println(Arrays.toString(arr2));

        // 测试3：偶数个元素
        int[] arr3 = {8, 4, 6, 2, 10, 1};
        mergeSort.mergeSort(arr3);
        System.out.println(Arrays.toString(arr3));

        // 测试4：已经有序
        int[] arr4 = {1, 2, 3, 4, 5};
        mergeSort.mergeSort(arr4);
        System.out.println(Arrays.toString(arr4));

        // 测试5：完全逆序
        int[] arr5 = {9, 8, 7, 6, 5, 4};
        mergeSort.mergeSort(arr5);
        System.out.println(Arrays.toString(arr5));

        // 测试6：重复元素
        int[] arr6 = {3, 1, 3, 2, 1, 5, 2};
        mergeSort.mergeSort(arr6);
        System.out.println(Arrays.toString(arr6));

        // 测试7：负数
        int[] arr7 = {-5, 3, -2, 0, 8, -1};
        mergeSort.mergeSort(arr7);
        System.out.println(Arrays.toString(arr7));

        // 测试8：只有一个元素
        int[] arr8 = {5};
        mergeSort.mergeSort(arr8);
        System.out.println(Arrays.toString(arr8));

        // 测试9：空数组
        int[] arr9 = {};
        mergeSort.mergeSort(arr9);
        System.out.println(Arrays.toString(arr9));

        // 测试10：null
        int[] arr10 = null;
        mergeSort.mergeSort(arr10);
        System.out.println(Arrays.toString(arr10));
    }
}
