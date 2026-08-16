package org.example.Arrays;

import java.util.Scanner;

public class Arrays_practice {
    Scanner scr = new Scanner(System.in);

    public void One_D_Array() {
        int[] a = new int[3];

        for (int i = 0; i < a.length; i++) {
            System.out.print("Enter numbers:");
            a[i] = scr.nextInt();
        }
        for (int k = 0; k < a.length; k++) {
            System.out.print(a[k] + " ");
        }
    }

    public void Two_D_Array() {
        int[][] a = new int[3][3];//{{1,2,3},{4,5,6},{7,8,9}}

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                System.out.print("Enter number:");
                a[i][j] = scr.nextInt();
            }
        }
        for (int k = 0; k < a.length; k++) {
            for (int x = 0; x < a[k].length; x++) {
                System.out.print(a[k][x] + "\t");
            }
            System.out.println();
        }
    }

    public void Three_D_Array() {
        int[][][] a = new int[3][3][3];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                for (int k = 0; k < a[j].length; k++) {
                    System.out.print("[" + i + "]" + "[" + j + "]" + "[" + k + "]" + ":");
                    a[i][j][k] = scr.nextInt();
                }
            }
        }
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                for (int k = 0; k < a[j].length; k++) {
                    System.out.print(a[i][j][k] + " ");
                }
            }
            System.out.println();
        }
    }

    public int Sum_arr(int LengthOfArray) {
        int[] a = new int[LengthOfArray];
        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            System.out.println("["+i+"]");
            a[i] = scr.nextInt();
            sum += a[i];
        }
        System.out.print("The sum of the array is:");
        return sum;
    }

    public int AvgOfArray(int NoOfElements){
        int [] a = new int[NoOfElements];
        for(int i = 0;i<a.length;i++){
            System.out.print("["+i+"]:");
            a[i]=scr.nextInt();
        }
        System.out.print("Your Array:");
        for(int j = 0 ; j<a.length;j++){
            System.out.print(a[j]+" ");
        }
        System.out.println("\t");
        int sum = 0;
        for(int k = 0;k<a.length;k++){
            sum+=a[k];
        }
        int avg = sum/(a.length);
        return avg;
    }
}
