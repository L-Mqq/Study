package org.mycode.StackQueue;

import java.util.Stack;

public class MyQueue {
    private Stack<Integer> inStack;
    private Stack<Integer> outStack;

    public MyQueue(){
        this.inStack = new Stack<>();
        this.outStack = new Stack<>();
    }

    //入队
    //时间复杂度 O(1)
    public void offer(int value){
        inStack.push(value);
    }

    //出队
    //平均时间复杂度 O(1)
    //因为弹出 n个能保证接下来的 n个元素不用再调用 loadmore。 O(n)/n
    public Integer poll(){
        if (outStack.isEmpty()){
            loadMore();
        }
        if (outStack.isEmpty()){
            return null;
        }
        return outStack.pop();

    }

    //获取队头元素
    //平均时间复杂度 O(1)
    public Integer peek(){
        if (outStack.isEmpty()){
            loadMore();
        }
        if (outStack.isEmpty()){
            return null;
        }
        return outStack.peek();
    }

    public boolean isEmpty(){
        return inStack.isEmpty() && outStack.isEmpty();
    }

    private void loadMore(){
       while (!inStack.isEmpty()){
           int elem = inStack.pop();
           outStack.push(elem);
       }
    }

    public static void main(String[] args) {
        MyQueue queue = new MyQueue();

        queue.offer(1);
        queue.offer(2);
        queue.offer(3);

        System.out.println(queue.poll()); // 1

        queue.offer(4);

        System.out.println(queue.peek()); // 2
        System.out.println(queue.poll()); // 2
        System.out.println(queue.poll()); // 3
        System.out.println(queue.poll()); // 4

        System.out.println(queue.poll()); // null
        System.out.println(queue.isEmpty()); // true
    }

}
