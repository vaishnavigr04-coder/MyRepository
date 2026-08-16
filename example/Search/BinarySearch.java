package org.example.Search;
import java.util.Arrays;
import java.util.Scanner;
import java.util.Collections.*;
public class BinarySearch {
    public BinarySearch(int[] arr) {
        Arrays.sort(arr);
        System.out.print(Arrays.toString(arr));

    }

    public BinarySearch() {
    }


    public int Binarysearch(int[] array, int searchElement) {
        int low = 0;
        int high = array.length - 1;
        int HalfLen = low + (high - low) / 2;
        int idx = 0;
        while (low <= high) {
            if (array[HalfLen] == searchElement) {
                idx = HalfLen;
            }
            if (searchElement < array[HalfLen]) {
                low = HalfLen - 1;
            } else {
                low = HalfLen + 1;
            }
        }
        return idx;
    }

    public void Binarysearch(int target,int[] rotatedArray) {
        int low = 0;
        int high1 = rotatedArray.length - 1;
        int idx = 0;
        int mid = low + (high1 - low) / 2;
        while (low <= high1) {

            if (target == rotatedArray[mid]) {
                idx = mid;
                System.out.print(idx);
                break;
            } else if (target < mid) {
                mid = mid + 1;
            } else if (target > mid) {
                mid = mid - 1;
            }
        }
    }
    public static int FindNums(int[] arr,int diff,int next,int LastElement){

        while(next<=LastElement){
            int mid = next+(LastElement-next)/2;
            if(arr[mid]==diff){
                return mid;
            }
            if(diff<arr[mid]){
                LastElement = mid-1;
            }
            if(diff>arr[mid]){
                next = mid+1;
            }
        }
        return -1;
    }
}
