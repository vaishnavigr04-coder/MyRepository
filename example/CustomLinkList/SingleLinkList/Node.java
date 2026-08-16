package org.example.CustomLinkList.SingleLinkList;

public class Node extends SingleLinkList {
    public int MyData;
    Node NextNode;

    public Node(int data) {
        this.MyData = data;
        this.NextNode = null;
    }
}
