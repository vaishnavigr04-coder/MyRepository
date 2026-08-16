package org.example.CustomBinaryTree;
    public class BinaryTree {
        BinaryTree left;
        BinaryTree right;
        int data;

        public void setdata(int data){
            this.data = data;
        }

        public void setleft(BinaryTree left){
            this.left = left;
        }

        public void setright(BinaryTree right){
            this.right = right;
        }

        public void getdata(){
            System.out.println(this.data);
        }

        public void getright() throws NullPointerException{
            System.out.println(this.right);
        }

        public void getleft() throws NullPointerException{
            System.out.println(this.left);
        }

        public void getrightdata() throws NullPointerException{
            try{
                System.out.println(this.right.data);
            }catch(NullPointerException e){
                System.out.println(e.getMessage());
            }
        }

        public void getleftdata() throws NullPointerException{
            try {
                System.out.println(this.left.data);
            }catch(NullPointerException e){
                System.out.println(e.getMessage());
            }
        }
        public BinaryTree getaddress(){
            return this;
        }
    }

