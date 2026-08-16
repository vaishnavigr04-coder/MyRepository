package org.example.Search;

import java.util.Arrays;

public class FindNums {
    public void FindNumbers(int[] arr,int target){
        Arrays.sort(arr);
        int [] result = new int[2];
        for (int j : arr) {
            int diff = target - j;
            int num2 = FindNums.search(arr, diff);
            if(num2!=-1) {
                result[0] = j;
                result[1] = num2;
            }
        }
        System.out.println(Arrays.toString(result));
    }

    private static int search(int[] arr,int diff) {
        int low = 0;
        int high = arr.length - 1;
        while(low!=high){

            int mid = low+(high - low)/2;

            if(mid == diff) {
                return mid;
            }
            if(diff<mid){
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }
        return -1;
    }
}
