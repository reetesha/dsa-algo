package com.leetcode;


public class LinkedList {

    public Node reverseList(Node head) {
        Node prev = null, curr = head,next=null;
        while (curr != null) {
            //1. store the next
            next = curr.next;
            //2. Reverse the pointers
            curr.next = prev;
            //3.move prev to curr
            prev = curr;
            //4. move curr to next
            curr = next;
        }

        return  prev;
    }
    public boolean hasCycle(Node head) {
    Node slow = head,fast=head;
    while (slow != null & fast!=null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
        if (slow == fast) {
            return true;
        }
    }
    return false;
    }
    public Node mergeTwoLists(Node list1, Node list2) {
        Node head = new Node(0);
        Node tail = head;
        while (list1 != null && list2 != null) {
            if (list1.val < list2.val) {
                tail.next = list1;
                list1 = list1.next;
            }else {
                tail.next = list2;
                list2 = list2.next;
            }
            tail = tail.next;
        }
        tail.next = list1 == null ? list2 : list1;
        return head.next;
    }


    public static void main(StringAlgo[] args) {
/*
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = head.next;
*/


        Node l1 = new Node(1);
        l1.next = new Node(2);
        l1.next.next = new Node(3);

        Node l2 = new Node(1);
        l2.next = new Node(2);
        l2.next.next = new Node(3);

        LinkedList linkedList = new LinkedList();
        Node mergeList = linkedList.mergeTwoLists(l1, l2);
        while (mergeList != null) {
            System.out.print(mergeList.val + " ");
            mergeList = mergeList.next;
        }
        //System.out.println(linkedList.hasCycle(head));
        /*Node reverseList = linkedList.reverseList(head);
        while (reverseList != null) {
            System.out.print(reverseList.val + " ");
            reverseList = reverseList.next;
        }*/


    }
}
class Node {
    int val;
    Node next;
    Node(int x) {
        val = x;
    }
}