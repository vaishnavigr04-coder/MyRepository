package org.example.CustomBinaryTree;

import java.util.Stack;

public class PostOrder {
    public void Traverse(BinaryTree node){
        if(node!=null){
            Traverse(node.left);
            Traverse(node.right);
            System.out.println(node.data);
        }
    }
    public void IterativeTraversal(BinaryTree node){
        Stack<BinaryTree> s1 = new Stack<>();
        Stack<BinaryTree> s2 = new Stack<>();
        s1.push(node);
        while(!s1.isEmpty()){
            BinaryTree temp = s1.pop();
            s2.push(temp);
            if(temp.right!=null){
                s1.push(temp.right);
            }
            if(temp.left!=null){
                s1.push(temp.left);
            }
        }
        while(!s2.isEmpty()){
            System.out.println(s2.pop().data);
        }
    }
}
