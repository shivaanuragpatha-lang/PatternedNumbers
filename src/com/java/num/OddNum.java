//Program for printing numbers whose product is odd number.
package com.java.num;
import java.util.Scanner;
public class OddNum {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number:");
        int n = sc.nextInt();
        System.out.println("Numbers whose product is Odd:");
          for(int num=1;num<=n;num++){
              int temp = num;
              int prod = 1;
              boolean isOdd= true;
              while(temp>0) {
                  int digit = temp % 10;
                  if(digit % 2 == 0) {
                      //numbers should be odd numbers for obtaining result as odd number.
                      isOdd = false;
                      break;
                  }
                  prod *= digit;
                  temp = temp / 10;
              }
              if(isOdd){
                  System.out.print(num+" ");
              }
          }

        sc.close();
    }
}
