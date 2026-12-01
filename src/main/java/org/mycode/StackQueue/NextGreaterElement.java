package org.mycode.StackQueue;

import java.util.Stack;

public class NextGreaterElement {
    public int[] nextGreaterElement(int[] nums){
        if (nums.length == 0 || nums == null){
            return nums;
        }

        int size = nums.length;
        int[] result = new int[size];
        Stack<Integer> stack = new Stack<>();

        for (int i= 0;i < nums.length;i++){
            while ( !stack.isEmpty() && nums[i] > nums[stack.peek()]){
                result[stack.pop()] = nums[i];
            }
            stack.push(i);
        }
        while (!stack.isEmpty()){
            result[stack.pop()] = -1;
        }
        return result;
    }

    public void printArr(int[] arr){
        for (int i= 0;i < arr.length;i++){
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) {
        NextGreaterElement nextGreaterElement = new NextGreaterElement();
        int[] result = nextGreaterElement.nextGreaterElement(new int[]{2,1,4,0,5,3});
        nextGreaterElement.printArr(result);

    }
}
