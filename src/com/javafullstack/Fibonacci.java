package com.javafullstack;

public class Fibonacci {
    public static void main(String[] args){
        fibonacci(7);
    }
    static void fibonacci(int n){
        int a = 0;
        int b = 1;
        for(int i = 0 ; i < n ; i++){
            System.out.println(a);
            int next = a + b;
            a = b;
            b = next;
        }
    }
}
//the time complexity will be 0(n) because the loop run once for every iteration for the arethmetic operaion. And the space complexity will be O(1) because its uses repeatable variables which cannot change on every iteration like a , b , next and i.
