package org.example.CustomLinkList.CircularLinkList;

public class CircularLinkListNode {
    int data;
    public CircularLinkListNode prev;
    public CircularLinkListNode next;
    public CircularLinkListNode(){

    }
    public CircularLinkListNode(int data){
       this.data = data;
       prev = null;
       next = null;
    }

}
