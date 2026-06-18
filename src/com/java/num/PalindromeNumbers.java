//Program for finding palindrome numbers untill given number.
package com.java.num;
import java.util.Scanner;
public class PalindromeNumbers {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number:");
        int n = sc.nextInt();
        System.out.println("Palindrome numbers between 1 and Given number:");
        for (int num = 10; num <= n; num++) {
            int reverse = 0;
            int temp = num;
            while(temp>0){
                int digit = temp%10;
                reverse = reverse * 10 + digit;
                temp = temp/10;
            }
            if(reverse == num){
                System.out.print(num+" ");
            }
        }
        sc.close();
    }
}
