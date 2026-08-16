package org.example.StaticInstanceBlock;

public class InstanceBlock{
    int a,b;

    static final int x = 5;

    public InstanceBlock(){
        System.out.print(x);
    }

    public InstanceBlock(int a,int b){
        System.out.print("This is Constructor.");
        this.a = a;
        this.b = b;
    }

    {
        System.out.println("This is Instance block.");
    }

    public int substract(){
        return a-b;
    }

}
