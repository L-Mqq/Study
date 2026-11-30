package org.mycode.StackQueue;

import java.util.ArrayDeque;
import java.util.Queue;

public class MyStack {
    private Queue<Integer> queue1;
    private Queue<Integer> queue2;

    public MyStack(){
       this.queue1 = new ArrayDeque<>();
       this.queue2 = new ArrayDeque<>();
    }

    //入栈
    //时间复杂度 O(1)
    public void push(int value){
        if (isEmpty()){
            queue1.offer(value);
        }else{
            if (queue1.isEmpty()){
                queue2.offer(value);
            }else {
                queue1.offer(value);
            }

        }

    }
    //出栈
    //时间复杂度 O(n)
    public Integer pop(){
        if (isEmpty()){
            return null;
        }
        if (queue2.isEmpty()){
            loadMore(queue2,queue1);
            return queue1.poll();
        }else {
            loadMore(queue1,queue2);
            return queue2.poll();
        }

    }

    //获取栈顶元素
    //时间复杂度 O(n)
    public Integer top(){
        if (isEmpty()){
            return null;
        }
        if (queue2.isEmpty()){
            loadMore(queue2,queue1);
            int topElem = queue1.poll();
            queue2.offer(topElem);
            return topElem;

        }else {
            loadMore(queue1,queue2);
            int topElem = queue2.poll();
            queue1.offer(topElem);
            return topElem;
        }
    }

    //判断栈是否为空
    public boolean isEmpty(){
        return queue1.isEmpty() && queue2.isEmpty();
    }

    private void loadMore(Queue<Integer> emptyQueue,Queue<Integer> noEmptyQueue){
        int size = noEmptyQueue.size();

        for (int i= 1;i <size;i++){
            int elem = noEmptyQueue.poll();
            emptyQueue.offer(elem);
        }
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
