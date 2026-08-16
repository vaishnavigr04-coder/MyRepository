package org.example.Arrays;

import java.util.Scanner;

public  class TwoDArraySum {
    public int TwoDArrSum(int r ,int c){
        Scanner scr  = new Scanner(System.in);
//         System.out.print("Enter Number of rows:");
//         r = scr.nextInt();
//         System.out.print("ENter Number of columns:");
//         c = scr.nextInt();
         int[][] arr = new int[r][c];//r=2,c=3 ; arr={{a,b,c},{d,e,f},{g,h,i}};arr[0]=={a,b,c};
        r = arr.length;
         for(int j=0; j<arr.length;j++){
             for(int i=0;i<arr[j].length;i++){
                 System.out.print("["+j+"]"+"["+i+"]");
                 arr[j][i] = scr.nextInt();
             }
             System.out.println();
         }
        for(int j=0; j<arr.length;j++){
            for(int i=0;i<arr[j].length;i++){
                System.out.print(arr[j][i]+" ");
            }
            System.out.println();
        }
         int sum = 0;
        for(int j=0; j<arr.length;j++){
            for(int i=0;i<arr[j].length;i++){
                sum+=arr[j][i];
            }
        }
        return sum;
    }
}
