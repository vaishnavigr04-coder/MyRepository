package org.example.CustomBinaryTree;

public class LevelTraversal {
    public void Traverse(BinaryTree node){
        while(node.left!=null){
            Traverse(node.left);
        }
        System.out.println(node.data);
        if(node.right!=null){
            System.out.println(node.right);
        }
    }
}
