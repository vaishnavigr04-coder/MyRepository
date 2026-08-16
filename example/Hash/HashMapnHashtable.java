package org.example.Hash;
import java.util.Iterator;
import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

public class HashMapnHashtable {
    Scanner s = new Scanner(System.in);
    public void sum() {
        HashMap<String, Integer> hash = new HashMap<>();
            int val = s.nextInt();
            while (val >0) {
                String key = s.next();
                int num = s.nextInt();
                hash.put(key, num);
                val--;
            }
        System.out.println(hash);
        int hash_len = hash.size();
        int a = s.nextInt();
        String key_a = "";
        String key_b = "";
        for (Map.Entry<String,Integer> i:hash.entrySet()) {
            for(Map.Entry<String, Integer> j:hash.entrySet()){
                if(i.getValue()+j.getValue()==a){
                    key_a = i.getKey();
                    key_b = j.getKey();
                    break;
                }
            }
        }
        System.out.println("["+key_a+","+key_b+"]");
    }

    public void map(){
        HashMap<String,Integer> hmap = new HashMap<>();
        hmap.put("a",2);
        hmap.put("d",7);
        hmap.put("u",4);
        hmap.put("y",9);

        HashMap<String,Integer> copy = (HashMap<String, Integer>) hmap.clone();
        Iterator it = copy.entrySet().iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }
    }
}
