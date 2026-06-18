//Program for printing sum of digits until single digit.
package com.java.num;

import java.util.Scanner;

public class SingleDigit {
    void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number:");
        int a = sc.nextInt();

        while (a >= 10) {
            int sum = 0;
            while (a>0) {
                int digit = a % 10;
                sum = sum + digit;
                a = a / 10;
            }
            a=sum;
            System.out.println("Single digit sum of given number: " + sum);
        }

        sc.close();

    }
}
