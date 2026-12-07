package org.mycode.Recursion;

public class Factorial {
    public int factorial(int n){
        if (n == 0 || n == 1){
            return 1;
        }

        return n * factorial(n - 1);
    }



    public static void main(String[] args) {
        System.out.println("factorial");
        Factorial sort = new Factorial();
        System.out.println(sort.factorial(5));
    }
}
