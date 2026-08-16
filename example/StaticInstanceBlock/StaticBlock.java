package org.example.StaticInstanceBlock;

public class StaticBlock extends InstanceBlock{
    int a,b;

    static {
        System.out.print("This is static block.");
    }

    public StaticBlock(){
        a = 0;
        b = 0;
    }
    public StaticBlock(int a,int b){
        System.out.print("This is Constructor.");
        this.a = a;
        this.b = b;
    }

    public int add(){
        return a+b;
    }

}
