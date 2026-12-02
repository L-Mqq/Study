package org.mycode.StackQueue;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class ValidParentheses {
    public boolean isValid(String s){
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
        ValidParentheses validParentheses = new ValidParentheses();
        String test1 = "(())";
        String test2 = "()[]{}";
        String test3 = "([{}])";

        System.out.println(validParentheses.isValid(test1));   //true
        System.out.println(validParentheses.isValid(test2));   //true
        System.out.println(validParentheses.isValid(test3));   //true


        String[] tests = {
                "()",
                "()[]{}",
                "{[()]}",
                "([{}])",
                "([)]",
                "((()",
                "())",
                "[",
                "]",
                "",
                "([()])"
        };

        for (String s : tests) {
            System.out.println(
                    "输入：" + s +
                            "，结果：" + validParentheses.isValid(s)
            );
        }

    }
}
