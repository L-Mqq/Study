package org.mycode.StackQueue;

import java.util.LinkedList;
import java.util.Queue;

//利用一个队列实现栈
public class MyStackWithOnQueue {
    private Queue<Integer> queue;

    public MyStackWithOnQueue(){
        this.queue = new LinkedList<>();
    }

    //时间复杂度 O(n)
    public void push(int x){
        queue.offer(x);
        int size = queue.size() - 1;
        for (int i = 0;i < size;i++){
            queue.offer(queue.poll());
        }
    }

    //时间复杂度 O(1)
    public Integer pop(){
       if (queue.isEmpty()){
           return null;
       }
        return queue.poll();
    }

    //时间复杂度 O(1)
    public Integer top(){
        if (queue.isEmpty()){
            return null;
        }
        return queue.peek();
    }

    public boolean isEmpty(){
        return queue.isEmpty();
    }

    public static void main(String[] args) {
        MyStack stack = new MyStack();

        // 1. 入栈
        stack.push(1);
        stack.push(2);
        stack.push(3);

        // 2. 获取栈顶
        System.out.println(stack.top()); // 3

        // 3. 出栈
        System.out.println(stack.pop()); // 3

        // 4. 再次获取栈顶
        System.out.println(stack.top()); // 2

        // 5. 继续出栈
        System.out.println(stack.pop()); // 2
        System.out.println(stack.pop()); // 1

        // 6. 判断是否为空
        System.out.println(stack.isEmpty()); // true
    }

}
