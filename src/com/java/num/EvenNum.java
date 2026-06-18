//Program for printing numbers whose some of digits is even.
package com.java.num;
import java.util.Scanner;
public class EvenNum {
    void main(){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println("Numbers whose sum is even:");
            for(int num=1;num<=n;num++){
                int temp=num;
                int sum=0;
                while(temp>0){
                    int digit = temp%10;
                    sum+=digit;
                    temp/=10;
                }
            if(sum%2==0){  //Even number id divisible by 2.
                System.out.print(num+" ");
            }
        }
        sc.close();
    }
}
