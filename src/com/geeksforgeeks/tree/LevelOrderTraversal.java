package com.geeksforgeeks.tree;

import java.util.ArrayDeque;
import java.util.Queue;

public class LevelOrderTraversal {
    void bfs(Node root){
        if(root==null){

        }
        Queue<Node> queue = new ArrayDeque<>();
        queue.add(root);

        while(!queue.isEmpty()){
            Node node = queue.poll();
            System.out.print(node.data);
            if(node.left!=null){
                queue.add(node.left);
            }
            if(node.right!=null){
                queue.add(node.right);
            }
        }
    }
    public static void main (String arg []){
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
        new LevelOrderTraversal().bfs(root);
    }
}
