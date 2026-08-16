package org.example.Hash;
import java.util.HashSet;
import java.util.Iterator;

public class Hashset {
    public void HashSet(){
        HashSet<String> hs = new HashSet<>();
        hs.add("English");
        hs.add("Marathi");
        hs.add("Hindi");
        hs.add("Geography");
        hs.add("History");
        hs.add("Civics");
        hs.add("Maths");
        hs.add("Science");

        HashSet<String> copyOfhs = new HashSet<>(hs);
        Iterator<String> it = copyOfhs.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }


    }
}
