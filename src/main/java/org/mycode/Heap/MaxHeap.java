package org.mycode.Heap;

import java.util.Arrays;

public class MaxHeap {

    private int[] heap;
    private int size;
    private int capacity;

    public MaxHeap(int capacity){
        this.capacity = capacity;
        heap = new int[capacity];
        size = 0;
    }

    //add 添加元素
//heapifyUp 上浮操作
//poll 删除并返回堆顶元素
//heapifyDown 下浮操作


    public void add(int target){
        if(size == capacity){
            capacity = capacity * 2;
            heap = Arrays.copyOf(heap,capacity);
        }
        heap[size] = target;
        size++;
        heapifyUp();
    }

    public void heapifyUp(){
        int index = size - 1;
        int parentIndex = (index - 1) / 2;
        while(parentIndex >= 0 && heap[index] > heap[parentIndex]){
            swap(index,parentIndex);
            index = parentIndex;
            parentIndex = (index - 1) / 2;
        }
    }

    public int poll(){
        int del = heap[0];
        heap[0] = heap[size - 1];
        size--;
        heapifyDown();
        return del;
    }

    public void heapifyDown(){
        int index = 0;
        int leftChildIndex = 2 * index + 1;
        int rightChildIndex = 2 * index + 2;
        while(leftChildIndex > 0 && leftChildIndex < size){
            int largeChildIndex = leftChildIndex;

            if(rightChildIndex > 0 && rightChildIndex < size && heap[rightChildIndex] > heap[leftChildIndex]){
                largeChildIndex = rightChildIndex;
            }

            if(heap[largeChildIndex] < heap[index]){
                break;
            }

            swap(largeChildIndex,index);
            index = largeChildIndex;
            leftChildIndex = 2 * index + 1;
            rightChildIndex = 2 * index + 2;
        }
    }


    private void swap(int a,int b){
        int temp;
        temp = heap[a];
        heap[a] = heap[b];
        heap[b] = temp;
    }

    public static void main(String[] args) {
        System.out.println("heap");

        // 初始容量设置为3，方便测试扩容
        MaxHeap heap = new MaxHeap(3);

        // 测试1：普通元素插入与删除
        heap.add(10);
        heap.add(30);
        heap.add(20);
        heap.add(50);
        heap.add(40);

        System.out.println("测试1：");
        for (int i = 0; i < 5; i++) {
            System.out.print(heap.poll() + " ");
        }

        // 测试2：负数和0
        heap.add(-10);
        heap.add(-5);
        heap.add(0);
        heap.add(-20);

        System.out.println("\n测试2：");
        for (int i = 0; i < 4; i++) {
            System.out.print(heap.poll() + " ");
        }

        // 测试3：重复元素
        heap.add(10);
        heap.add(20);
        heap.add(20);
        heap.add(10);

        System.out.println("\n测试3：");
        for (int i = 0; i < 4; i++) {
            System.out.print(heap.poll() + " ");
        }

        // 测试4：单个元素
        heap.add(100);
        System.out.println("\n测试4：");
        System.out.println(heap.poll());

        // 测试5：连续插入和删除
        heap.add(10);
        heap.add(30);

        System.out.println("测试5：");
        System.out.print(heap.poll() + " ");

        heap.add(50);
        heap.add(20);
        System.out.print(heap.poll() + " ");
        System.out.print(heap.poll() + " ");
        System.out.print(heap.poll() + " ");

        // 测试6：大量插入，检查扩容
        System.out.println("\n测试6：");
        for (int i = 1; i <= 20; i++) {
            heap.add(i);
        }

        for (int i = 0; i < 20; i++) {
            System.out.print(heap.poll() + " ");
        }
    }
}
