package com.javafullstack;

public class ArmstronNumber {

    public static void main(String [] args){
        System.out.println(isArmnStrong(153));
    }
    static boolean isArmnStrong(int n){
        if (n < 0) {
            return false;
        }

        int digits = 1;
        for (int remaining = n; remaining >= 10; remaining /= 10) {
            digits++;
        }

        long sum = 0;
        int remaining = n;

        do {
            int digit = remaining % 10;

            long power = 1;
            for (int i = 0; i < digits; i++) {
                power *= digit;
            }

            sum += power;
            remaining /= 10;
        } while (remaining > 0);

        return sum == n;
    }
}
