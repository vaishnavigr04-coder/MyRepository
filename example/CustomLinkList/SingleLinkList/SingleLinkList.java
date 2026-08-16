package org.example.CustomLinkList.SingleLinkList;

public class SingleLinkList{
    Node Head;
    public SingleLinkList() {
        this.Head=null;

    }
    public void AddNodeAtBeg(int data){
        Node newNode = new Node(data) ;
        newNode.NextNode = Head;
        Head = newNode;
    }

    public void RemNodeAtIdx(int data){
        Node temp = Head;
        Node prev = null;

        if(temp==null){
            return;
        }

        while(temp.NextNode!=null && temp.MyData!=data) {
            prev = temp;
            temp = temp.NextNode;
            if(temp.MyData==data){
                prev.NextNode = temp.NextNode;
            }
        }

        if(temp.MyData==data){
            Head = temp.NextNode;
        }

        if(temp==null){
            return;
        }
        prev =temp;
        temp=temp.NextNode;

    }

    public void RemNodeFromEnd() {
        Node temp = Head;
        Node prev = null;
        while (temp.NextNode != null) {
            prev = temp;
            temp = temp.NextNode;
        }
        if(prev != null) {
            prev.NextNode = null;
        }
    }

    public void RemNodeFromBeg() {

        if(this.Head==null){
            return;
        }
        this.Head = this.Head.NextNode;
    }

    public void traverse(){
        Node curr = Head;
        while(curr!=null){
            System.out.print(curr.MyData+" ");
            curr = curr.NextNode;
        }
        System.out.println();
    }

    public void reverse(){
        Node temp = Head;
        Node prev = null;
        Node next = null;
        if(Head==null){
            System.out.print("No linklist Available.");
        }
        while(temp!=null){
            next = temp.NextNode;
            temp.NextNode = prev;
            prev = temp;
            temp = next;
        }
        Head = prev;
    }

    public void MiddleElement(){
        Node fast = Head;
        Node slow = Head;
        if(Head==null){
            System.out.print("No linklist Available.");
        }
        while(fast!=null&&fast.NextNode!=null){
            fast = fast.NextNode.NextNode;
            slow = slow.NextNode;
        }
        if(fast==null){
            System.out.print(slow.MyData);
        }

    }


}
