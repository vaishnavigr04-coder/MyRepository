package org.example.DynamicPro;

import java.util.HashMap;
import java.util.Map;

public class Memoization {
    private static Map<Integer,Integer> map = new HashMap<>();
    public static int fibo(int n){
        if(n<=1){
            return n;
        }
        if(!map.containsKey(n)){
            map.put(n,fibo(n-1)+fibo(n-2));
        }
        return map.get(n);
    }
    private static Map<Integer,Integer> m = new HashMap<>();
    public static int rodCutting(int price[],int length){
        if(length<=0){
            return 0;
        }
        if(!m.containsKey(length)) {
            int max = Integer.MIN_VALUE;
            for (int i = 1; i <= length; i++) {
                max = Math.max(max, price[i - 1] + rodCutting(price, length - i));
            }
            m.put(length,max);
            return max;
        }else{
            return m.get(length);
        }
    }
    static Map<Integer,Integer> table = new HashMap<>();
    public static void table(int range,int n){
        if(range==0){
            return;
        }
        if(!table.containsKey(range)) {
            int num = range*n;
            System.out.print(num+" ");
            table(range - 1, n);
            table.put(range-1,num);
        }else{
            table.get(range-1);
        }
    }




}
