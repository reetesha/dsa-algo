package com.prep;

import javax.swing.tree.TreeNode;
import java.util.*;

public class TreeTest {

    public static void main(String arg[]) {
        TreeTest treeTest = new TreeTest();

        treeTest.traverseDFS(treeTest.createTree());

    }
    class Node {
        Node left;
        Node right;
        int val;
        Node(int item) {
            val = item;
            left = right = null;
        }
    }
    //TreeClass
    public Node createTree(){
        Node rootNode = new Node(1);

        rootNode.left = new Node(2);
        rootNode.right = new Node(3);

        //left of 2
        rootNode.left.left = new Node(4);
        rootNode.left.right = new Node(5);

        //left of 3
        rootNode.right.left = new Node(6);
        rootNode.right.right = new Node(7);
        return rootNode;

    }
    void traverseBFS(Node root) {
        Queue<Node> queue = new LinkedList<>();

        queue.add(root);

        while (!queue.isEmpty()) {
            //remove root from Queue
            Node currentNode = queue.poll();
            System.out.println(currentNode.val);
            //add left and right node to queue
            if (currentNode.left != null) {
                queue.add(currentNode.left);
            }
            if (currentNode.right != null) {
                queue.add(currentNode.right);
            }

        }

        /*//remove root from Queue
        Node currentNode1 = queue.poll();
        System.out.println(currentNode1.val);
        //add left and right node to queue
        queue.add(currentNode1.left);
        queue.add(currentNode1.right);

        //remove root from Queue
        Node currentNode2 = queue.poll();
        System.out.println(currentNode2.val);
        //add left and right node to queue
        queue.add(currentNode2.left);
        queue.add(currentNode2.right);

        Node currentNode3 = queue.poll();
        System.out.println(currentNode3.val);
        //add left and right node to queue
        queue.add(currentNode3.left);
        queue.add(currentNode3.right);*/

    }

    void traverseDFS(Node root) {
        Stack<Node> stack = new Stack<>();

        stack.push(root);

        while (!stack.isEmpty()) {
            //remove root from Queue
            Node currentNode = stack.pop();
            System.out.println(currentNode.val);
            //add left and right node to stack
            if (currentNode.right != null) {
                stack.push(currentNode.right);
            }
            if (currentNode.left != null) {
                stack.push(currentNode.left);
            }
        }
    }

    void traverseDFSReverse(Node root) {
        Stack<Node> stack = new Stack<>();

        stack.push(root);

        while (!stack.isEmpty()) {
            //remove root from Queue
            Node currentNode = stack.pop();
            System.out.println(currentNode.val);
            //add right & left node to stack
            if (currentNode.left != null) {
                stack.push(currentNode.left);
            }
            if (currentNode.right != null) {
                stack.push(currentNode.right);
            }

        }
    }

}

