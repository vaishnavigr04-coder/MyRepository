package org.example.QuestionsPractice;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class Graphs {
    public int vertice;
    public Map<Integer, List<Integer>> list;

    public Graphs(int vertice) {
        this.vertice = vertice;
        list = new HashMap<>();
        for(int i=0;i<vertice;i++){
            list.put(i,new LinkedList<>());
        }
    }
    public void addNode(int source,int destination){
        list.get(source).add(destination);
        list.get(destination).add(source);
    }

    public void remNode(int source,int destination){
        list.get(source).remove(destination);
        list.get(destination).remove(source);
    }

    public void print(){
        for(int j=0;j<vertice;j++) {
            for (int i : list.get(j)) {
                System.out.print(i + " ");
            }
        }
    }
}
