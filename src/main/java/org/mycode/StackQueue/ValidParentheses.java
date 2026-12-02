package org.mycode.StackQueue;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class ValidParentheses {
//    法一：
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
//    法二
    public boolean isValidTest(String s){
        if (s == null){
            return false;
        }

        Map<Character,Character> map = new HashMap<>();
        map.put('(',')');
        map.put('[',']');
        map.put('{','}');

        Stack<Character> stack = new Stack<>();
        for(Character c:s.toCharArray()){
            if (map.containsKey(c)){
                stack.push(c);
            } else if (!stack.isEmpty() && c == map.get(stack.peek())) {
                stack.pop();
            }else {
                return false;
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {
        ValidParentheses validParentheses = new ValidParentheses();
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

        System.out.println("--------------------------------------");

        for (String s : tests) {
            System.out.println(
                    "输入：" + s +
                            "，结果：" + validParentheses.isValidTest(s)
            );
        }
    }
}
