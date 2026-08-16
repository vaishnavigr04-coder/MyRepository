package org.example.MainClasses;
import org.example.Interfaces.Interfaces;

import java.util.Scanner;

/*import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */

//Scanner s = new Scanner(System.in);
//int num = s.nextInt();
//int[] arr = new int[num];
//        for(int i=0;i<arr.length;i++){
//int n = s.nextInt();
//arr[i] = n;
//        }
//int counter=0;
//        for(int i=0;i<arr.length;i++){
//int subarr = 0;
//            for(int j=i;j<arr.length;j++){
//subarr+=arr[j];
//
//        if(subarr<0){
//counter++;
//        }
//        }
//        }
//        System.out.println(counter);
//    }
//            }*/




/*DoNotTerminate.forbidExit();

		try{
			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			int num = Integer.parseInt(br.readLine().trim());
			Object o;// Must be used to hold the reference of the instance of the class Solution.Inner.Private
            //Object n = new Solution();
            Solution.Inner i =  new Solution.Inner();
           o = i.new Private();
           System.out.println(num +" is "+((Solution.Inner.Private)o).powerof2(num));
           String Power = ((Solution.Inner.Private)o).powerof2(num);
		System.out.println("An instance of class: " + o.getClass().getCanonicalName() + " has been created");

		}//end of try

		catch (DoNotTerminate.ExitTrappedException e) {
			System.out.println("Unsuccessful Termination!!");
		}
	}//end of main
	static class Inner{
		private class Private{
			private String powerof2(int num){
				return ((num&num-1)==0)?"power of 2":"not a power of 2";
			}
		}
	}//end of Inner

}//end of Solution

class DoNotTerminate { //This class prevents exit(0)

    public static class ExitTrappedException extends SecurityException {

		private static final long serialVersionUID = 1L;
    }

    public static void forbidExit() {
        final SecurityManager securityManager = new SecurityManager() {
            @Override
            public void checkPermission(Permission permission) {
                if (permission.getName().contains("exitVM")) {
                    throw new ExitTrappedException();
                }
            }
        };
        System.setSecurityManager(securityManager);*/

public class Example implements Interfaces {










    public Example(){

    }
    public Example(String Name) {
        System.out.println("Hi " + Name + " !");
        System.out.println("I am a Constructor of Example Class");
    }
    public Example (int n){
        System.out.println(n*n);
    }
    public void example(){

//        Example2 ee = new Example2();
//        System.out.println(ee.My_password);
//        ee.My_password = 488;
//        System.out.println(ee.My_password);
        Scanner s = new Scanner(System.in);
        int i = s.nextInt();
        double d = s.nextDouble();
        s.nextLine();
        String str = s.nextLine();
        System.out.println("Int:"+i);
        System.out.println("Double:"+d);
        System.out.println("String:"+str);
    }
    @Override
    public void AnyWork(){
        System.out.print("hii");
    }

    @Override
    public void MakeSounds() {
        System.out.print("bark..");
    }

    @Override
    public void add(int a, int b) {
        System.out.print(a+b);
    }
}
