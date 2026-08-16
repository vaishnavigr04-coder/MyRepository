package org.example.op;
import java.util.HashMap;
import java.util.Map;
//import java.util.Scanner;

public class Arithmatic_op {

    public int calcTotal(){
        //Scanner scr = new Scanner(System.in);
        Map<String,Integer> map = new HashMap<> ();
        map.put("Apple",55);
        map.put("banana",10);
        map.put("grapes",76);
        int sum=map.get("Apple")+map.get("banana")+map.get("grapes");
        return sum;
    }
}
