package org.example.Greedy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FractionKnapsack {
    public double Maxprofit(int[] w,int[] v,int capacity){
        List<items> list = new ArrayList<>();
        for(int i=0;i<w.length;i++){
            list.add(new items(w[i],v[i]));
        }
        Collections.sort(list,(a,b)->Double.compare((double) b.v/b.w,(double) a.v/a.w ));
        double profit = 0;
        for(items i : list){
            if(capacity>=i.w){
                profit+=i.v;
                capacity-=i.w;
            }else{
                profit+=(double)(i.v/i.w)*capacity;
                break;
            }
        }
        return profit;
    }
}
class items{
    int w;
    int v;
    public items(int w,int v){
        this.w = w;
        this.v = v;
    }
}
