package org.example.Sorting;

import java.util.Arrays;

public class BubbleSort {
    public void bubbleSort(){
        int[] array = {5,3,9,1,2,8,4,0,7,6};
        for(int i=0;i<array.length;i++){
            for(int j=i+1;j<array.length;j++){
                if(array[i]>array[j]){
                    int temp = array[j];
                    array[j] = array[i];
                    array[i] = temp;
                }
            }
        }
        System.out.print(Arrays.toString(array));
    }
}
