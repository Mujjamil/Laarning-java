package com.javafullstack;

public class Factorial {
    public static void main(String[] args){
        System.out.println("The Factorial of 5 is:"+fact(5));
    }
    static int factorial(int n){
        int result = 1;
        for(int i = 1 ; i <= n ; i++){
            result *= i;
        }
        return result;
    }//used loop for iterating on every element and then multiplied with result and the space complexity will be O(1) because the result and i is reused until its get the result
    //the time complexity will be O(n) because the loop perform the interation until its get the result.
    static int fact(int n){
       if(n == 0 || n == 1){
           return 1;
       }
       return n * fact(n-1);
    }//used recurssion method it will stop until base condition will be satisfied.

    //the time and space comlexity for this will be O(n) and O(n) because its using recursiveness

}
