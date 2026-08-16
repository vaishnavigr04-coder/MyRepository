package org.example.Arrays;

import java.util.Scanner;

public class SearchInArray {
    public void Search(int row , int column){
        String[][] Arr = new String[row][column];
        Scanner scr  = new Scanner(System.in);
        for(int i=0;i<Arr.length;i++){
            for(int j=0;j<Arr[i].length;j++){
                System.out.print("["+i+"]"+"["+j+"]:");
                Arr[i][j]=scr.next();
            }
        }
        for(int i=0;i<Arr.length;i++){
            for(int j=0;j<Arr[i].length;j++){
                System.out.print(Arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("Enter desired elements:");
        String SearchEle = scr.next();
        boolean b = true;
        for(int i=0;i<Arr.length;i++){
            for(int j=0;j<Arr[i].length;j++){
                if(Arr[i][j].equals(SearchEle)){
                    b = true;
                    System.out.println(b);
                }
                else {
                    b = false;
                }
            }
        }
        System.out.println(b);
    }
}
