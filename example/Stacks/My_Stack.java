package org.example.Stacks;
import java.util.*;
public class My_Stack {
    public void CreateStack(){
        Scanner scr = new Scanner(System.in);
        Stack<Integer> s  = new Stack<>();
        System.out.println("Enter the size of your Stack:");
        int size = scr.nextInt();
        for(int i=0;i<size;i++){
            int input = scr.nextInt();
            s.add(input);
        }
        System.out.println(s);
    }
}
