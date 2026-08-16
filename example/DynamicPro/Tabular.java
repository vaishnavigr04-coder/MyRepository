package org.example.DynamicPro;

import java.util.Arrays;

public class Tabular {

    public static int fibonacci(int n){
        if(n<=1){
            return n;
        }
        int[] arr = new int[n+1];
        arr[0] = 0;
        arr[1] = 1;
        for(int i=2;i<=n;i++){
            arr[i] = arr[i-1]+arr[i-2];
        }
        return arr[n];
    }
    public static int rodCutting(int[] price,int len){
        int[] dp = new int[len+1];
        dp[0] = 0;
        for(int i=1;i<=len;i++){
            int maxProfit = Integer.MIN_VALUE;
            for(int j=1;j<=i;j++){
                maxProfit = Math.max(maxProfit,price[j-1]+dp[i-j]);
            }
            dp[i] = maxProfit;
        }
        return dp[len];
    }
    public static int KnapScak(int[] weight,int[] values,int capacity){
        int[][] dp = new int[weight.length+1][capacity+1];
        for(int i=1;i<=weight.length;i++){
            for(int j=0;j<=capacity;j++){
                if(weight[i-1]<=j){
                    dp[i][j] = Math.max(dp[i-1][j],values[i]+dp[i+1][j-weight[i-1]]);
                }
                else{
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[weight.length][capacity];
    }
    public static int Coin(){
        int[] Coins = {1,2,3,4,5};
        int amount = 6;
        int[] dp = new int[amount+1];
        Arrays.fill(dp,amount+1);
        dp[0] = 0;
        for(int i=1;i<=amount;i++){
            for(int c : Coins){
                if(c<=i){
                   dp[i] = Math.min(dp[i],dp[i-c]+1);
                }
            }
        }
        return dp[amount]>amount? -1 : dp[amount];
    }
    public static void table(int n,int range){
        int [] table = new int[range+1];
        table[0] = n;
        if(n<=0){
            return;
        }
        for(int i=1;i<=range;i++){
            table[i] = table[i-1]+n;
        }
        System.out.println(Arrays.toString(table));
    }
}
