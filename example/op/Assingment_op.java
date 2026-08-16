package org.example.op;

public class Assingment_op {
    int My_savings=100000;
    public int transfer(int amount){
        My_savings+=amount;
        return My_savings;
    }
    public int withDraw(int amount){
        My_savings-=amount;
        return My_savings;
    }
    public void show_My_Savings(){
        System.out.println(My_savings);
    }
}
