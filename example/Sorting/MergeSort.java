package org.example.Sorting;

public class MergeSort {
    public void mergeSort(int[] arr){
        if(arr==null||arr.length<=1){
            return;
        }
        int n = arr.length;
        int [] temp = new int[n];
        mergeSort(arr,temp,0,n-1);
    }

    private void mergeSort(int[] arr, int[] temp, int left, int right) {
        if(left<right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, temp, left, mid);
            mergeSort(arr, temp, mid + 1, right);
            merge(arr, temp, left, mid, right);//2,3,4,5,6,7,8,9,1,0,11,1,21,31,4,8
        }
    }

    private void merge(int[] arr, int[] temp, int left, int mid, int right) {
        for(int i=left;i<=right;i++){temp[i] = arr[i];}
        int i = left;
        int j = mid+1;
        int k = left; //left of original array.

        while(i<=mid&&j<=right){
            if(temp[i]<=temp[j]) {
                arr[k] = temp[i];
                i++;
            }else{
                arr[k] = temp[j];
                j++;
            }
            k++;
        }

        while(i<=mid){
            arr[k] = temp[i];
            k++;
            i++;
        }

    }

    /*public static void mergeSort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int n = arr.length;
        int[] temp = new int[n];
        mergeSort(arr, temp, 0, n - 1);
    }*/

    /*private static void mergeSort(int[] arr, int[] temp, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, temp, left, mid);
            mergeSort(arr, temp, mid + 1, right);
            merge(arr, temp, left, mid, right);
        }
    }

    private static void merge(int[] arr, int[] temp, int left, int mid, int right) {
        // Copy both parts into the temp array
        for (int i = left; i <= right; i++) {
            temp[i] = arr[i];
        }

        int i = left;
        int j = mid + 1;
        int k = left;

        // Merge the temp arrays back into arr[left..right]
        while (i <= mid && j <= right) {
            if (temp[i] <= temp[j]) {
                arr[k] = temp[i];
                i++;
            } else {
                arr[k] = temp[j];
                j++;
            }
            k++;
        }

        // Copy the remaining elements of left subarray into arr
        while (i <= mid) {
            arr[k] = temp[i];
            k++;
            i++;
        }
    }*/
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
