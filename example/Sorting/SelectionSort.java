package org.example.Sorting;

import java.util.Arrays;

public class SelectionSort {
    public void selection_sort(){
        int[] array = {5,3,9,1,2,8,4,0,7,6};
        for(int i=0;i<array.length;i++){
            int smallest = array[i];
            for (int j=i+1;j<array.length;j++){
                if(array[j]<smallest){
                    int temp = smallest;
                    smallest = array[j];
                    array[j] = temp;
                }
            }
            array[i] = smallest;
        }
        System.out.println(Arrays.toString(array));
    }
}
