package com.geeksforgeeks.tree;

public class BinarySearchTree {
    public boolean isValidBST(TreeNode root) {
        //from leaf you can stop the decision making
        if(root==null) return true;
        if(root.left==null && root.right==null){
            return true;
        }

        boolean lans= isValidBST(root.left);
        boolean rans= isValidBST(root.right);

        if(lans && rans){


            if(root.left!=null && root.left.val<root.val && root.right!=null && root.val<root.right.val){
                return true;
            }

        }

        return false;
    }

    public TreeNode searchBST(TreeNode root, int val) {
        if(root==null) {
            return root;
        }
        if(root.val==val) {
            return root;
        }else if(val<root.val){
            return searchBST(root.left,val);
        }else{
            return searchBST(root.right,val);
        }
    }

    public TreeNode insert(TreeNode root, int key) {
        // code here
        if(root==null) {
            return root;
        }
        if(root.val==key) {
            return root;
        }else if(key<root.val){
            return insert(root.left,key);
        }else{
            return insert(root.right,key);
        }
    }
    public static void main(String arg[]){
    // Create the following binary tree
        //       1
        //      / \
        //     2   3
        //    / \
        //   4   5

        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        //root.left.left = new TreeNode(4);
        //root.left.right = new TreeNode(5);
        TreeNode node = new BinarySearchTree().searchBST(root,4);
    }
}

// Definition for a binary tree node.
class TreeNode {
     int val;
     TreeNode left;
     TreeNode right;
     TreeNode() {}
     TreeNode(int val) { this.val = val; }
     TreeNode(int val, TreeNode left, TreeNode right) {
         this.val = val;
         this.left = left;
         this.right = right;
     }
 }
