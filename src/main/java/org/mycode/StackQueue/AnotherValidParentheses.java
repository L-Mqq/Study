package org.mycode.StackQueue;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class AnotherValidParentheses {
//    priorityOrder = "([{"  优先级从高到低
//    内部的优先级要大于外部
    public boolean isValid(String s ,String priorityOrder){
        if (s == null || s.length() % 2 == 1){
            return false;
        }

        Map<Character,Character> map = new HashMap<>();
        map.put('(',')');
        map.put('[',']');
        map.put('{','}');

        Stack<Character> stack = new Stack<>();
        for (int i = 0;i < s.length();i++){
            if (map.containsKey(s.charAt(i))){
               if (!stack.isEmpty() && priorityOrder.indexOf(s.charAt(i)) > priorityOrder.indexOf(stack.peek())){
                   return false;
               }
                stack.push(s.charAt(i));
            }
            if (map.containsValue(s.charAt(i))){
                if (stack.isEmpty() ||  map.get(stack.pop()) != s.charAt(i)){
                    return false;
                }
            }
        }
        if (!stack.isEmpty()){
            return false;
        }
        return true;
    }

    public static void main(String[] args) {

        AnotherValidParentheses anotherValidParentheses = new AnotherValidParentheses();

        String priorityOrder = "([{";

        String[] tests = {
                "",
                "()",
                "[]",
                "{}",
                "()[]{}",
                "((()))",
                "{{[]}}",
                "([)]",
                "((()",
                "())",
                "[(])",
                "{[}",
                "]",
                "{[()]}",
                "{([])}",
                "({})",
                "[{()}]",
                "[({})]",
                "{{()}}"
        };

        for (String s : tests) {
            System.out.println(
                    "输入：" + s +
                            "，结果：" + anotherValidParentheses.isValid(s,priorityOrder)
            );
        }
    }
}
