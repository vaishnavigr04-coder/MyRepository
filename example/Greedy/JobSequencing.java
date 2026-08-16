package org.example.Greedy;
import java.util.ArrayList;
import java.util.List;

public class JobSequencing {
     public static class job{
        char id;
        int deadline;
        int profit;
        public job(char id, int deadline,int profit) {
            this.id = id;
            this.deadline = deadline;
            this.profit = profit;
        }
    }
    public static List<Character> jobSeq(List<job> list){
        list.sort((a, b) -> b.profit - a.profit);
        int maxDeadline = 0;
        for(job job : list){
            maxDeadline = Math.max(maxDeadline,job.deadline);
        }
        boolean[] bool = new boolean[maxDeadline+1];
        List<Character> result = new ArrayList<>();
        for(job j : list){
            for(int i=Math.min(maxDeadline,j.deadline);i>0;i--){
                if(!bool[i]){
                    bool[i] = true;
                    result.add(j.id);
                    break;
                }
            }
        }
        return result;
    }
}
