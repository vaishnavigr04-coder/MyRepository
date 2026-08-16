package org.example.CustomBinaryTree;

import java.util.Stack;

public class BinarySearchTree {
    public TreeNode root;
    public BinarySearchTree(){
        root = null;
    }
    public void insert(int data){
        root = insertNode(root,data);
    }

    private TreeNode insertNode(TreeNode root, int data) {
        if(root==null){
            root = new TreeNode(data);
            return root;
        }
        if(data<root.data){
            root.left =  insertNode(root.left,data);
        }else if(root.data<data){
            root.right =  insertNode(root.right,data);
        }
        return root;
    }
    public void Traverse(){
        inorder(root);
    }

    private void inorder(TreeNode root) {
        if(root!=null){
            inorder(root.left);
            System.out.println(root.data);
            inorder(root.right);
        }
    }

    public boolean isPresent(int data){
        return findNode(root,data);
    }
    private boolean findNode(TreeNode root,int data){
        if(root==null){
            return false;
        }
        if(root.data == data){
            return true;
        }

        else if(data<root.data){
            return findNode(root.left,data);
        }
        else {
            return findNode(root.right,data);
        }
    }
    public  int minVal(TreeNode root){
        int minval = root.data;
        while(root.left!=null){
            minval = root.left.data;
            root = root.left;
        }
        return minval;
    }
    public  void predecessorSuccessor(TreeNode root,int data,TreeNode[] result){
        if(root==null){
            return;
        }
        if(root.data==data){
            if(root.left!=null){
                TreeNode temp = root.left;
                if(temp.right!=null){
                    temp = temp.right;
                }
                result[0] = temp;
            }
            if(root.right!=null){
                TreeNode temp = root.right;
                if(root.left!=null){
                    temp = temp.left;
                }
                result[1] = temp;
            }
            return;
        }
        if(data<root.data) {
            result[1] = root;
            predecessorSuccessor(root.left, data, result);
        }
        if(data>root.data){
            result[0] = root;
            predecessorSuccessor(root.right,data,result);
        }
    }
    public int Kthsmallest(int k){
        return smallest(k,root);
    }

    private int smallest(int k, TreeNode root) {
        Stack<TreeNode> s = new Stack<>();
        TreeNode node = root;
        int count = 0;
        while (node != null || !s.isEmpty()) {
            while (node != null) {
                s.push(node);
                node = node.left;
            }
            node = s.pop();
            count++;
            if (count == k) {
                return node.data;
            }
            node = node.right;
        }
        return -1;
    }
     public TreeNode ancestor(TreeNode root, int q , int p){
        TreeNode node = root;
        if(root==null){
            return null;
        }
        if(p<root.data&&q<root.data){
            return ancestor(root.left,p,q);
        }
        else if(p>root.data&&q>root.data){
            return ancestor(root.right,p,q);
        }else{
            return root;
        }
    }
}
