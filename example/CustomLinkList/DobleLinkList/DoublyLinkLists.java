package org.example.CustomLinkList.DobleLinkList;

import java.awt.geom.Arc2D;

public class DoublyLinkLists{
    DoubleNode Head;
    public void InsertNode (int data){
        DoubleNode newNode = new DoubleNode(data);
        if(Head!=null){
            Head.prev = newNode;
            newNode.next = Head;
            Head = newNode;
            System.out.println("Node Inserted Successfully");
        }
        else{
            Head = newNode;
            System.out.println("Node Inserted Successfully");
        }
    }
    public void deleteNode(int data){
        DoubleNode pre=null;
        // condition 1 - no link list.
        if(Head==null){
            System.out.print("No LinkList Found!");
            return;
        }
        //condition 2 - data found at head.head = head.next : head=null or head!=null;
        if(Head.data==data){
            Head = Head.next;
            if(Head!=null){
                Head.prev = null;
            }
        }
        DoubleNode temp=Head;
        // till temp is not null->if temp.data=data and if prev of temp is not null
        // then make next of temp.pre = temp.next.
        //then->if next of temp is not null then make prev of next , temp.prev;
        while(temp!=null){
            if(temp.data==data){
                if(temp.prev!=null){
                    temp.prev.next = temp.next;
                }
                if(temp.next!=null){
                    temp.next.prev = temp.prev;
                }
                return;
            }
            pre = temp;
            temp = temp.next;
        }
    }
    public void reverse(){
        if(Head==null){
            System.out.print("No Link List available");
            return;
        }
        DoubleNode temp=Head;
        DoubleNode pre=null;
        DoubleNode Next;
        while(temp!=null){
            Next = temp.next;
            temp.next = temp.prev;
            pre = temp;
            temp = Next;
        }
        Head = pre;
    }

    public void MiddleElement(){
        if(Head==null){
            System.out.println("No LinkList Found!");
            return;
        }
        DoubleNode fast = Head;
        DoubleNode slow = Head;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }
        System.out.println(slow.data);
    }

    public void GetNode(int data) {
        int datacopy;
        int nextdata;
        int predata;
        if (Head == null) {
            System.out.print("No link List Found!");
        }
        if (Head != null && Head.data == data) {
            datacopy = Head.data;
            System.out.println("Current data:" + datacopy);
            if (Head.next != null) {
                nextdata = Head.next.data;
                System.out.println("Next data:" + nextdata);
            } else {
                System.out.println("Next data:0");
            }
            System.out.println("previous data:0");
            return;
        }
        DoubleNode temp = Head;
        DoubleNode pre = null;
        while (temp != null) {
            if (temp.data == data) {
                datacopy = temp.data;
                System.out.println("Current data:" + datacopy);
            }
            if (temp.next != null) {
                nextdata = temp.next.data;
                System.out.println("Next data:" + nextdata);
            } else {
                System.out.println("Next data:0");
            }
            if (temp.prev != null) {
                predata = temp.prev.data;
                System.out.println("previous data:" + predata);
            } else {
                System.out.println("previous data:0");
            }
            return;
        }
        pre = temp;
        temp = temp.next;
    }

    public void Traverse(){
        DoubleNode temp=Head;
        DoubleNode pre=null;
        while(temp!=null){
            System.out.print("["+temp.data+"]"+"<->");
            pre = temp;
            temp = temp.next;
        }
        System.out.println();
    }
    public void BubbleSortLinkList(){
        if(Head == null){
            System.out.println("No link list found!");
            return;
        } else if (Head.next == null) {
            System.out.println(Head.data);
            return;
        }

        DoubleNode temp = Head;

        while(temp!=null) {
            DoubleNode x = temp.next;
            while(x!=null) {
                if (temp.data > x.data) {
                    int datasaver = temp.data;
                    temp.data = x.data;
                    x.data = datasaver;
                }
                x = x.next;
            }temp = temp.next;
        }
    }
    public void SelectionsortLinkList(){
        if(Head==null){
            System.out.println("LinkList not found!");
            return;
        }
        else if(Head.next==null){
            System.out.println(Head.data);
            return;
        }

        DoubleNode temp = Head;
        while(temp!=null){
            DoubleNode minimumvalue = temp;
            DoubleNode x = temp.next;
            while(x!=null){
                if(minimumvalue.data>x.data){
                    minimumvalue = x;
                }
                x = x.next;
            }
            if(minimumvalue != temp){
                int data = temp.data;
                temp.data = minimumvalue.data;
                minimumvalue.data = data;
            }
            temp = temp.next;
        }
    }

}

