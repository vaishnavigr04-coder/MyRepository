package org.example.Greedy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ActivitySelection {
    public List<Integer> activity(int[]s,int[] f){
        List<Integer> act = new ArrayList<>();
        int n = s.length;
        List<Activity> list = new ArrayList<>();
        for(int i=0;i<n;i++){
            list.add(new Activity(s[i],f[i]));
        }
        list.sort(Comparator.comparingInt(Activity::getftime));//1,2  4,7  3,9  9,11  8,13
        act.add(0);
        int prev = list.getFirst().getftime();
        for(int i=0;i<n;i++){
            if(list.get(i).getstime()>=prev){
                act.add(list.get(i).stime);
                prev = list.get(i).getftime();
            }
        }
        return act;
    }
}
