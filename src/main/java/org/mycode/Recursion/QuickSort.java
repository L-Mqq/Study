package org.mycode.Recursion;

import java.util.Arrays;

public class QuickSort {
    //核心函数： 快速排序的函数 + 分区的函数

    //函数主要入口，用户进行调用的入口
    public void quickSort(int[] array) {
        if (array == null || array.length == 0) {
            return;
        }
        quickSort(array, 0, array.length - 1);
    }

    private void quickSort(int[] array ,int left,int right){
        //1.递归出口
        if (left >= right){
            return;
        }

        //2.找到基准 进行后续分区
        int pivot = partition(array,left,right);
        //3.排序左边
        quickSort(array,left,pivot - 1);
        //4.排序右边
        quickSort(array,pivot + 1,right);
    }


    private int partition(int[] array,int left,int right){
        //1.选择pivot
        int pivot = array[right];

        //2.对剩余元素进行比较 交换
       int i = left;
       int j = right - 1;
       while(i <= j){
           if (array[i] <= pivot){
               i++;
           }else {
               swap(array,i,j);
               j--;
           }
       }

        //3.交换pivot
        swap(array,i,right);

        //4.返回pivot
        return i;
    }

    private void swap(int[] array,int i, int j){
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    public static void main(String[] args) {
        System.out.println("quicksort");
        QuickSort sort = new QuickSort();

        // 测试1：普通数组
        int[] arr1 = {5, 2, 8, 1, 9, 3};
        sort.quickSort(arr1);
        System.out.println(Arrays.toString(arr1));

        // 测试2：已经有序
        int[] arr2 = {1, 2, 3, 4, 5};
        sort.quickSort(arr2);
        System.out.println(Arrays.toString(arr2));

        // 测试3：完全逆序
        int[] arr3 = {9, 8, 7, 6, 5};
        sort.quickSort(arr3);
        System.out.println(Arrays.toString(arr3));

        // 测试4：存在重复元素
        int[] arr4 = {3, 5, 3, 2, 5, 1};
        sort.quickSort(arr4);
        System.out.println(Arrays.toString(arr4));

        // 测试5：只有一个元素
        int[] arr5 = {7};
        sort.quickSort(arr5);
        System.out.println(Arrays.toString(arr5));

        // 测试6：空数组
        int[] arr6 = {};
        sort.quickSort(arr6);
        System.out.println(Arrays.toString(arr6));

        // 测试7：null
        int[] arr7 = null;
        sort.quickSort(arr7);
        System.out.println(Arrays.toString(arr7));
    }
}
