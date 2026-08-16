package org.example.Hash;
import java.util.Map;
import java.util.Hashtable;

public class AsciiValue {
    public void Name(String name){
        Hashtable<String,Integer> AsciiTable = new Hashtable<>();
        for(int i=97;i<=122;i++){
            char alpha = (char) (i);
            String alphabet = String.valueOf(alpha);
            AsciiTable.put(alphabet,i);
        }
        String ascii_name = "";
        for(int i=0;i<name.length();i++) {
            char n = name.charAt(i);
            for(Map.Entry<String, Integer> k:AsciiTable.entrySet()){
                if(String.valueOf(n).equals(k.getKey())){
                    ascii_name+=String.valueOf(k.getValue());
                }
            }
        }
        System.out.print(" ASCII code of "+name+" is "+ascii_name);
    }
}
