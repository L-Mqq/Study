package org.mycode.Heap;

import java.util.PriorityQueue;

public class PriorityQueueExample {

    public static void main(String[] args) {
        System.out.println("priority queue");

        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();

        priorityQueue.offer(3);
        priorityQueue.offer(2);
        priorityQueue.offer(1);


        System.out.println(priorityQueue.peek());

        System.out.println("-------------------");

        while (!priorityQueue.isEmpty()){
            System.out.println(priorityQueue.poll());
        }
    }
}
