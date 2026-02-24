package com.geeksforgeeks.tree;

import java.util.ArrayList;

public class BinaryTreeTraversal {

    public void preOrder(Node root) {
        //  code here
        if(root==null){
            return ;
        }
        System.out.println(root.data);
        preOrder(root.left);
        preOrder(root.right);

    }

    public void inOrder(Node root) {
        //  code here
        if(root==null){
            return ;
        }
        inOrder(root.left);
        System.out.println(root.data);
        inOrder(root.right);

    }
    int height(Node root){
        if(root==null){
            return 0;
        }
        int l=height(root.left);
        int r=height(root.right);
        return Math.max(l,r)+1;
    }
    public void postOrder(Node root) {
        //  code here
        if(root==null){
            return ;
        }
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data + " ");

    }

    public boolean identical(Node root1, Node root2) {
        //  code here
        if(root1==null && root2==null){
            return true;
        }

        if(root1==null && root2!=null){
            return false;
        }
        if(root2==null && root1!=null){
            return false;
        }
        if(root1.data!=root2.data){
            return false;
        }

        boolean lans=identical(root1.left, root2.left);
        //System.out.println(root.data);
        boolean rans=identical(root1.right, root1.right);
        boolean res=false;
        if(lans && rans){
            res=true;
        }else{
            res=false;
        }
        return res;
    }

    public int diameter(Node root) {
        // code here
        if(root==null){
            return 0;
        }
        int ldiameter = diameter(root.left);
        int rdiameter = diameter(root.right);
        int ans=0;
        ans = Math.max(ldiameter+rdiameter,ans);
        return ans+1;
    }

    public int leastCommonAncestor(Node root, int n1, int n2) {
        // code here
        if(root==null){
            return -1;
        }

        if(root.data==n1){
            return n1;
        }
        if(root.data==n2){
            return n2;
        }
        int lans = diameter(root.left);
        int rans = diameter(root.right);
        if(lans==-1 && rans==-1){
            return -1;
        }

        if(lans==-1 || rans==-1){
            if(lans==-1 ){
                return rans;
            }else{
                return lans;
            }
        }

        return root.data;
    }


    public static void main(String arg[]){
        // Create the following binary tree
        //       1
        //      / \
        //     2   3
        //    / \
        //   4   5

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);

        Node root1 = new Node(1);
        root1.left = new Node(2);
        root1.right = new Node(13);
        root1.left.left = new Node(4);
        root1.left.right = new Node(5);
        //root1.right.right = new Node(6);
        ArrayList<Integer> result = new ArrayList<>();
        new BinaryTreeTraversal().preOrder(root);
        //new BinaryTreeTraversal().inOrder(root);postOrder
        //new BinaryTreeTraversal().postOrder(root);
        //System.out.println(new BinaryTreeTraversal().height(root));
        //System.out.println(new BinaryTreeTraversal().identical(root, root1));
        //System.out.println(new BinaryTreeTraversal().diameter(root));
    }

}
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}
