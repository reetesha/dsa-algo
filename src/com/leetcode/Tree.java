package com.leetcode;

import java.util.Queue;
import java.util.LinkedList;
import java.util.Stack;

public class Tree {
    int diameter = 0;
    public int maxDepthRecursive(TreeNode root) {
        if (root == null) return 0;
        return 1+ Math.max(maxDepthRecursive(root.left), maxDepthRecursive(root.right));
    }

    public int maxDepthBFS(TreeNode root) {
        if (root == null) return 0;

        //1. Initialize the queue to traverse the tree level by level
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        int depth = 1;

        //Loop until the queue is empty
        while (!queue.isEmpty()) {
            int levelSize = queue.size();

            //Traverse all the nodes at the current level
            for (int i = 0; i < levelSize; i++) {
                TreeNode curr = queue.poll();
                if (curr.left != null) queue.add(curr.left);
                if (curr.right != null) queue.add(curr.right);
            }

            //Increment height after traversing each level
            depth++;
        }

        return depth-1;
    }

    public int maxDepthDFS(TreeNode root) {
        if (root == null) {
            return 0;
        }

        Stack<TreeNode> nodeStack = new Stack<>();
        Stack<Integer> depthStack = new Stack<>();

        nodeStack.push(root);
        depthStack.push(1);

        int maxDepth = 1;
        while (!nodeStack.isEmpty()) {
            TreeNode curr = nodeStack.pop();
            int currentDepth = depthStack.pop();
            maxDepth = Math.max(maxDepth, currentDepth);

            if (curr.left != null){
                nodeStack.push(curr.left);
                depthStack.push(currentDepth+1);
            }
            if (curr.right != null) {
                nodeStack.push(curr.right);
                depthStack.push(currentDepth+1);
            }
        }
        return maxDepth;
    }


    public TreeNode invertTree(TreeNode root) {
        if (root == null) return null;

        //swap the children
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;


        root.left = invertTree(root.left);
        root.right = invertTree(root.right);
        return root;
    }
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if(p==null && q==null){
            return true;
        }
        if(p==null||q==null){
            return false;
        }
        if(p.val!=q.val){
            return false;
        }

        return (isSameTree(p.left,q.left) && isSameTree(p.right,q.right));
    }

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {

        if (root == null && subRoot != null) {
            return false;
        }

        if (root == null && subRoot ==null ){
            return true;
        }
        //It's a clarification question during interview, but leetcode consider this
        if ( root != null && subRoot == null) {
            return true;
        }
        if ( isSameTree(root, subRoot))
            return true;

        return ( isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot));
    }
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        //if (root == null) return null;
        TreeNode curr = root;
        while (curr != null) {
            if (p.val > curr.val  && q.val> curr.val) {
                curr = curr.right;
            }
            else if (p.val < curr.val && q.val < curr.val) {
                curr = curr.left;
            }
            else {
                return curr;
            }
        }
        return curr;
    }
    //LongestPath
    public int Dfs(TreeNode root) {
        if (root == null) return 0;

        int leftLongestPath = Dfs(root.left);
        int rightLongestPath = Dfs(root.right);

        //Calculate max diameter of tree for current node
        diameter = Math.max(diameter, leftLongestPath + rightLongestPath);
        // return Height of Tree
        return Math.max(leftLongestPath, rightLongestPath)+1;
    }

    public int diameterOfBinaryTree(TreeNode root) {
        Dfs(root);
        return diameter;

    }
    public boolean isBalanced(TreeNode root) {
        int height = getHeight(root);
        if(height==-1) return false;

        return true;
    }
    public int getHeight(TreeNode root) {
        if (root == null) return 0;

        //post order traversal
        int leftHeight = getHeight(root.left);
        int rightHeight = getHeight(root.right);
        if(leftHeight==-1 || rightHeight==-1){
            return -1;
        }

        if (Math.abs(leftHeight - rightHeight) > 1) {
            return -1;
        }

        return Math.max(leftHeight, rightHeight) + 1;
    }
    public static void main(StringAlgo[] args) {
        // Representation of the input tree:
        //     12
        //    /  \
        //   8   18
        //  / \
        // 5   11
        /*TreeNode root = new TreeNode(12);
        root.left = new TreeNode(8);
        root.right = new TreeNode(18);
        root.left.left = new TreeNode(5);
        root.left.right = new TreeNode(11);*/

        // Representation of the input tree:
        //     12
        //    /  \
        //   8   18
        //  / \
        // 5   11
        TreeNode root = new TreeNode(12);
        root.left = new TreeNode(8);
        root.right = new TreeNode(18);
        root.left.left = new TreeNode(5);
        root.left.right = new TreeNode(11);

        TreeNode root1 = new TreeNode(8);
        root1.left = new TreeNode(5);
        root1.right = new TreeNode(11);

        //System.out.println(new Tree().maxDepthRecursive(root));
        //System.out.println(new Tree().maxDepthDFS(root));
        //System.out.println(new Tree().isSubtree(root, root1));
        TreeNode result= new Tree().lowestCommonAncestor(root, root.left,root.right);
        System.out.println(result.val );


    }
}

/**
 * Definition for a binary tree node.
*/

 class TreNode {
      int val;
      TreNode left;
      TreNode right;
      TreNode() {}
      TreNode(int val) { this.val = val; }
      TreNode(int val, TreNode left, TreNode right) {
          this.val = val;
          this.left = left;
          this.right = right;
      }
 }

