package org.example.QuestionsPractice;
import java.util.*;
import java.util.Scanner;

public class LinkedLists {

    public static LinkedList<Integer> linklist = new LinkedList<Integer>();

    public void Link(int num){
        Scanner s = new Scanner(System.in);

        for(int i=0;i<num;i++){
            System.out.print(i+":");
            int ele = s.nextInt();
            linklist.add(ele);
        }
        for(int i=0;i<num;i++){
            int ele = linklist.get(i);
            System.out.print(ele+" ");
        }
    }
    public void AddELe(int index,int num){

        linklist.add(index,num);

        System.out.println();
        for(int i=0;i<linklist.size();i++){
            int ele = linklist.get(i);
            System.out.print(ele+" ");
        }
    }
    public void RemEle(int index){
        linklist.remove(index);
        for(int i=0;i<linklist.size();i++){
            int ele = linklist.get(i);
            System.out.print(ele+" ");
        }
    }
}
