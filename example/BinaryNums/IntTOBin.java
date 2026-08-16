package org.example.BinaryNums;

public class IntTOBin {
    public void inttobin(int n){
        int bin=0;
        String binnum = "";
        while(n!=0){
            bin=n%2;
            binnum+=bin;
            n/=2;
        }
        StringBuilder b = new StringBuilder(binnum);
        System.out.print(b.reverse());
    }
}
