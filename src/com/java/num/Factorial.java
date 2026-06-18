//Program for printing sum of factorial of digits from a given number.
package com.java.num;
import java.util.Scanner;
public class Factorial {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number:");
        int n=sc.nextInt();
        int OriginalNumber=n;
        int sum=0;
        while(n>0){
            int  digit=n%10;
            int fact=1;
            for(int i=1;i<=digit;i++) {
                fact = fact * i;
            }
            sum=sum+fact;
            n=n/10;
        }
        System.out.println("Sum of factorial of digits in "+OriginalNumber+" is "+sum);
        sc.close();

    }
}
