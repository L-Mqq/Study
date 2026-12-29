package org.mycode.Heap;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class GetMinElems {

    public List<Integer> getMinElems(int[] array,int k){

        List<Integer> result =  new ArrayList<>();

        if(array == null || array.length == 0 ||k > array.length){
            return result;
        }

        Comparator<Integer> comparator = (a, b) -> b - a;

        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>(comparator);


        for(int num : array){

           if (priorityQueue.size() < k){

                priorityQueue.offer(num);

            }else if (!priorityQueue.isEmpty() && priorityQueue.peek() > num){

                priorityQueue.poll();
                priorityQueue.offer(num);
            }
        }


        while(!priorityQueue.isEmpty()){
            result.add(priorityQueue.poll());
        }

        return result;

    }

    public static void main(String[] args) {

        GetMinElems solution = new GetMinElems();

        // 测试1：普通数组
        System.out.println("测试1：" +
                solution.getMinElems(new int[]{4, 2, 3, 5, 1}, 2));

        // 测试2：包含重复元素
        System.out.println("测试2：" +
                solution.getMinElems(new int[]{3, 1, 2, 1, 5}, 3));

        // 测试3：包含负数和0
        System.out.println("测试3：" +
                solution.getMinElems(new int[]{-3, 5, 0, -1, 2}, 3));

        // 测试4：k等于1
        System.out.println("测试4：" +
                solution.getMinElems(new int[]{5, 3, 8, 2}, 1));

        // 测试5：k等于数组长度
        System.out.println("测试5：" +
                solution.getMinElems(new int[]{3, 2, 1}, 3));

        // 测试6：k等于0
        System.out.println("测试6：" +
                solution.getMinElems(new int[]{1, 2, 3}, 0));

        // 测试7：空数组
        System.out.println("测试7：" +
                solution.getMinElems(new int[]{}, 0));

        // 测试8：单个元素
        System.out.println("测试8：" +
                solution.getMinElems(new int[]{10}, 1));
    }
}
