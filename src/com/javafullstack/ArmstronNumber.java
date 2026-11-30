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

//“I count the digits first. Then I take each digit using modulo 10, raise it to the digit count, and add it to a running sum. I use integer division to remove each digit. Finally, I compare the sum with the original number. With repeated multiplication, the time is O(d squared), and the auxiliary space is O(1).”
