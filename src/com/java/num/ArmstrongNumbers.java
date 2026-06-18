//Program for printing Armstrong numbers between 1 and given numbers.
package com.java.num;
import java.util.Scanner;
public class ArmstrongNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        System.out.println("Armstrong numbers between 1 and given number is:");
        for (int num = 1;  num<= n; num++) {
            int temp = num;
            int count = 0;
            int sum = 0;
            int temp2 = num;
            while (temp2 > 0) {
                temp2 = temp2 / 10;
                count += 1;
            }
            while (temp > 0){
                int digit = temp % 10;
                sum+=(int)Math.pow(digit,count);
                temp = temp / 10;
            }
            if (sum == num) {
                System.out.print(num+" ");
            }
        }
        sc.close();

    }
}
