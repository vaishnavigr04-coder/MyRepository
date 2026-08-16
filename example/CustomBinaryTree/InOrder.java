package org.example.CustomBinaryTree;

import java.util.Stack;

public  class InOrder {
    public  void Traverse(BinaryTree node){
        if(node!=null) {
            Traverse(node.left);
            System.out.println(node.data);
            Traverse(node.right);
        }
    }
    public void IterativeTraverse(BinaryTree node){
        if(node==null){
            return;
        }
        BinaryTree temp = node;
        Stack<BinaryTree> s = new Stack<>();
        while(temp!=null||!s.isEmpty()){
            while(temp!=null){
                s.push(temp);
                temp = temp.left;
            }
            temp = s.pop();
            System.out.println(temp.data);
            temp = temp.right;
        }
    }
}
