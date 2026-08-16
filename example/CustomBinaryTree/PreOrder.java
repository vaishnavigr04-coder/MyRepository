package org.example.CustomBinaryTree;

import java.util.Stack;

public class PreOrder {
    public void Traverse(BinaryTree node){
        if(node!=null){
            System.out.println(node.data);
            Traverse(node.left);
            Traverse(node.right);
        }
    }
    public void IterativeTraversal(BinaryTree node){
        Stack<BinaryTree> s = new Stack<>();
        s.push(node);
        while(!s.isEmpty()){
            BinaryTree temp = s.pop();
            System.out.println(temp.data);
            if(temp.right!=null){
                s.push(temp.right);
            }
            if(temp.left!=null){
                s.push(temp.left);
            }
        }
    }
}
