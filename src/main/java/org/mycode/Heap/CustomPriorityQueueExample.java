package org.mycode.Heap;

import java.util.Comparator;
import java.util.PriorityQueue;

public class CustomPriorityQueueExample {

    public static void main(String[] args) {

        //Lambda表达式
        //Comparator<Integer> comparator = (a,b) -> b - a;

        //重写方法
        Comparator<Integer> comparator = new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2 - o1;
            }
        };


        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>(comparator);

        priorityQueue.offer(22);
        priorityQueue.offer(33);
        priorityQueue.offer(44);

        while (!priorityQueue.isEmpty()){
            System.out.print(priorityQueue.poll() + " ");
        }


    }
}
