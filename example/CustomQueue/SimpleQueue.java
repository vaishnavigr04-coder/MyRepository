package org.example.CustomQueue;

import java.util.ArrayList;
import java.util.Scanner;

public class SimpleQueue {
    int size;
    public SimpleQueue(int size){
        this.size = size;
    }
    Scanner s = new Scanner(System.in);
    int[] queue = new int[size];
    int front = -1;
    int rare = -1;
    public void EnQueue(int ele){
        if(rare == (size-1)){
            System.out.println("Error!Overflow Condition.");
        }else{
            rare+=1;
            queue[rare] = ele;
            if(front==-1){
                front++;
            }
        }
    }
    public void DeQueue(){
        if(front==-1){
            System.out.print("Error!Underflow Condition.");
        }else{
            if(front==rare){
                front=rare=-1;
            }
            else{
                front++;
            }

        }
    }
    public void showQueue(){
        for(int i =0;i<size;i++){
            System.out.println(queue[i]+" ");

        }
    }
}
