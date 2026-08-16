package org.example.Greedy;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class Huffman {
    static class Node{
        char c;
         int freq;
        Node l;
        Node r;
        public Node(char c,int freq){
            this.c = c;
            this.freq = freq;
        }
        public Node(int freq,Node l,Node r){
            this.freq = freq;
            this.l = l;
            this.r = r;
        }
    }
    public  static Map<Character,String> buildCode(Map<Character,Integer> map){
        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(Node->Node.freq));
        for(Map.Entry<Character,Integer> e : map.entrySet()){
            pq.offer(new Node(e.getKey(),e.getValue()));
        }
        while (pq.size() > 1) {
            Node l = pq.poll();
            Node r = pq.poll();
            Node parent = new Node(l.freq+r.freq,l,r);
            pq.offer(parent);
        }
        Node root = pq.poll();
        Map<Character,String> code = new HashMap<>();
        generateCode(root,"",code);
        return code;
    }
    public static void generateCode(Node n, String s, Map<Character, String> m){
        if(n==null){
            return;
        }
        if(n.c!='\0'){
            m.put(n.c,s);
        }
        generateCode(n.l,s+"0",m);
        generateCode(n.r,s+"1",m);
    }
}
