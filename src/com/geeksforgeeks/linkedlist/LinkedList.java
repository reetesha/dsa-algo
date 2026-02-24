package com.geeksforgeeks.linkedlist;

import java.util.HashMap;
import java.util.HashSet;

public class LinkedList {

    //* Insert at the end
    public void insertEnd(ListNode head){
        ListNode dummy= head;

        while(dummy.next!=null){
            dummy= dummy.next;
        }
        ListNode nn= new ListNode(5);
        dummy.next=nn;
    }

    //* Insert at the start

    //* Insert at the middle


    //* Delete at end

    //* Delete at start

    //* Delete at middle

    //length of the Linked List
    int LengthOfList(ListNode head){
        if(head ==null) return 0;

        ListNode temp = head;
        int count=0;
        while(temp!=null){
            count++;
            temp = temp.next;
        }
        return count;
    }

    void deleteNode(ListNode node, int n){

    }
    //Delete nth node from the end
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int length =LengthOfList(head);
        ListNode temp2=head;
        if(head.next == null){
        return null;
        }
        for(int i=0;i<length-n-1;i++){

            temp2 = temp2.next;
        }
        if(temp2.next!=null){
            temp2.next= temp2.next.next;
        }
        return head;
    }

    //Print the middle of the linked List
    ListNode middleNode(ListNode head){

        ListNode slow = head;
        ListNode fast = head;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

        //Rotate a linked List

    public ListNode rotateRight(ListNode head, int k) {



        //1. Calculate Length
        ListNode temp= head;
        int length=0;
        while(temp!=null){
            length++;
            temp = temp.next;
        }
        k=length%3;

        //1. Place tail

        ListNode tail= head;

        for(int i=0;i<length-k-1;i++){
            tail = tail.next;
        }

        //2. Place temp
        ListNode temp2= tail;
        while(temp2.next!=null){
            temp2=temp2.next;
        }

        //3. Rotate
        if(temp2!=null){
            temp2.next= head;
        }

        if(head!=null){
            head= tail.next;
        }
        tail.next= null;

        return head;

    }

    public ListNode reverseList(ListNode head) {
        if(head.next==null){
            return head;
        }
        ListNode chotaNode=reverseList(head.next);

        ListNode temp=chotaNode;

        while(temp.next!=null){
            temp= temp.next;
        }

        temp.next = head;
        head.next = null;

        return chotaNode;
    }

    public ListNode reverseListIterate(ListNode head) {
        ListNode temp=head, curr=head, prev=null;

        while(temp.next!=null){

            temp= temp.next;
            curr.next= prev;
            prev=curr;
            curr=temp;
        }
        return head;
    }
    public ListNode reverseListIterate(ListNode head, int left, int right) {
        ListNode temp=head, curr=head, prev=null;

        while(temp.next!=null){
            //if()
            temp= temp.next;
            curr.next= prev;
            prev=curr;
            curr=temp;
        }
        return head;
    }

    public boolean hasCycleUsingHashSet(ListNode head) {
        ListNode temp= head;
        HashSet<ListNode> set= new HashSet<ListNode>();
        while(temp!=null && temp.next!=null){
            if(set.contains(temp)){
                return true;
            }else{
                set.add(temp);
            }
            temp=temp.next;
        }
        return false;
    }

    public boolean hasCycle(ListNode head) {
        ListNode slow= head;
        ListNode fast= head;
        while(slow!=null && fast!=null && fast.next!=null){
                slow= slow.next;
                fast= fast.next.next;
                if(slow==fast){
                    return true;
                }
        }
        return false;
    }

    public int lengthOfLoop(ListNode head) {

        // code here
        ListNode slow= head;
        ListNode fast= head;
        while(slow!=null && fast!=null && fast.next!=null){
            slow= slow.next;
            fast= fast.next.next;
            if(slow==fast){
                break;
            }
        }
        int count = 0;
        ListNode sslow=fast;
        while(sslow!=null && sslow.next!=null){
            sslow= sslow.next;
            count++;
            if(sslow==fast){
                return count;
            }
        }

        return 0;
     /*   ListNode temp= head;
        HashMap<ListNode, Integer> map= new HashMap<ListNode,Integer>();
        int i=0;
        while(temp!=null && temp.next!=null){
            if(map.containsKey(temp)){
                return i-map.get(temp);
            }else{
                map.put(temp, i++);
            }
            temp=temp.next;
        }
        return 0;*/
    }

    //* create a Linked list of n nodes
    public void create(ListNode head){
        ListNode dummy= head;
        int i=1;
        while(i<=1){
            ListNode nn= new ListNode(++i);
            dummy.next=nn;
            dummy= dummy.next;
        }
    }

    //* Travers Linked List
    public void traverseList(ListNode head){
        ListNode dummy= head;
        while(dummy!=null){
            System.out.println(dummy.data);
            dummy= dummy.next;
        }
    }

    //142. Linked List Cycle II
    public ListNode detectCycle(ListNode head) {
        ListNode slow= head;
        ListNode fast= head;
        if(head.next==null){
            return null;
        }
        while(fast!=null && fast.next!=null){
            slow= slow.next;
            fast= fast.next.next;
            if(slow==fast){
                break;
            }
        }
        if(fast==null){
            return null;
        }
        slow=head;
        while(slow!=fast && fast!=null && fast.next!=null){
            slow= slow.next;
            fast=fast.next;
        }
        return slow;
    }
    //* Insert from begining

    //* Insert at end
    //* Insert in between

    public ListNode removeElements(ListNode head, int val) {

        ListNode sentinel = new ListNode(0);
        sentinel.next= head;

        ListNode prev= sentinel, curr= head;
        while(curr!=null){
         if(curr.data== val){
             prev.next=curr.next;
         }else{
             prev= curr;
         }
         curr= curr.next;
        }

    return sentinel.next;

        /* Reetesh Code
        ListNode temp=head;
        while(temp!=null ){
            if(temp.data==val){
                if(head.next!=null){
                    head=head.next;
                    temp=head;
                }else{
                    temp=null ;
                    head=null;
                }

            }
            else if(temp.next!=null && temp.next.data==val){
                if(temp.next.next!=null){
                    temp.next= temp.next.next;
                }else{
                    temp.next=null;
                }
            }else {
                temp= temp.next;
            }
        }*/
        //return head;
    }

    public void reorderList(ListNode head) {
        //base condition
        if(head==null && head!=null){
            return;
        }

        //1. Dive linked in half /find middle of linked list
        ListNode slow=head, fast=head;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }

        //1. Reverse second half of linked List
        ListNode second = slow.next;
        slow.next=null;
        ListNode prev=null, curr=second, next=null;
        while(curr!=null){
            //1. store the next
            next= curr.next;
            //2. Reverse pointers
            curr.next=prev;
            //3. Move prev to curr
            prev= curr;
            //4. Move curr to next
            curr=next;
        }

        //3 Merge patition Linked List
        ListNode first=head, temp1=null, temp2=null;
        while(prev!=null && first.next!=null){
            temp1=first.next;
            first.next= prev;

            temp2=prev.next;
            prev.next=temp1;

            first= temp1;
            prev= temp2;
        }


    }
    ListNode tail(ListNode tail){
        while(tail.next!=null){
            tail= tail.next;
        }
        return tail;
    }

    public ListNode reverseBetween(ListNode head, int left, int right) {

        if(head==null || head.next==null || left==right || left>right){
            return head;
        }
        ListNode dummy=new ListNode(0),curr=head, next=null;
        dummy.next = head;

        ListNode lPrev=dummy;
        for(int i=1;i<left;i++){
            lPrev = lPrev.next;
            curr=curr.next;
        }
        ListNode subListHead = curr;
        ListNode prev=null;

        for(int j=1;j<=right-left+1;j++){
                next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
        }

        lPrev.next=prev;
        subListHead.next = curr;
        return dummy.next;
    }

    //* create a Linked list of n nodes
    /*public void create(ListNode head){
        ListNode dummy= head;
        int i=1;
        while(i<=1){
            ListNode nn= new ListNode(++i);
            dummy.next=nn;
            dummy= dummy.next;
        }
    }*/

    /*138. Copy List with Random Pointer */
    public Node copyRandomList(Node head) {

        if(head==null){
            return head;
        }
        //Create a new list with same value and insert the node in between
        Node curr=head;
        while(curr!=null){
            Node nn = new Node(curr.val);
            nn.next= curr.next;
            curr.next= nn;
            curr= nn.next;
        }

        //copy random pointers
        curr=head;
        while(curr!=null){
            if(curr.random!=null){
                curr.next.random = curr.random.next;
            }

            curr= curr.next.next;
        }

        //Seperate the list
        curr= head;
        Node newHead= head.next;
        Node newCurr=head.next;
        while(curr!=null){
            curr.next= newCurr.next;
            curr= curr.next;

            if(curr!=null){
                newCurr.next= curr.next;
                newCurr = newCurr.next;
            }

        }

        return newHead;
    }
    public static void main(String arg[]){
        Node n1 = new Node(7);
        Node n2 = new Node(13);
        Node n3= new Node(11);
        Node n4 = new Node(10);
        Node n5 = new Node(1);

        n1.next=n2;
        n2.next=n3;
        n3.next=n4;
        n4.next=n5;
        n5.next=null;

        n1.random = null;
        n2.random = n1;
        n3.random = n4;
        n4.random = n3;
        n5.random = n1;

        Node res=new LinkedList().copyRandomList(n1);
        //

        // 10 -> 20 -> 30 -> 40
      /*  ListNode n1 = new ListNode(3);
        ListNode n2 = new ListNode(5);
        ListNode n3 = new ListNode(3);
        ListNode n4 = new ListNode(4);

        ListNode n5 = new ListNode(5);

        ListNode n6 = new ListNode(5);
        ListNode n7 = new ListNode(6);

        ListNode head = n1;
        head.next = n2;
        *//*head.next.next = n3;
        head.next.next.next = n4;
        head.next.next.next.next = n5;
        *//*new LinkedList().reverseBetween(head, 1,2);*/
        //new LinkedList().reorderList(head);reverseBetween
        /*head.next.next.next.next = n5;
        head.next.next.next.next.next = n6;
        head.next.next.next.next.next.next = n7;*/
        //new LinkedList().insertEnd(head);
        //new LinkedList().removeElements(head,2);
        /*head.next.next =n1;*/
        /*head.next.next.next = n4;
        head.next.next.next.next = n2;*/
        //ListNode res= new LinkedList().detectCycle(head);
        //new LinkedList().traverseList(head);

     /*   ListNode head1 = new ListNode(1);
        System.out.println("=====Create Linked list Start =========");
        new LinkedList().create(head1);
        System.out.println("=====Create Linked list end =========");
        new LinkedList().traverseList(head1);
        System.out.println("=====Insert atend Start =========");
        new LinkedList().insertEnd(head1);
        System.out.println("=====Insert attend Completed =========");
        new LinkedList().traverseList(head1);
        System.out.println("Length = head1= "+new LinkedList().LengthOfList(head1));*/
        //ListNode res= new LinkedList().removeNthFromEnd(head1, 2);
        //System.out.println(res.data);
        //new LinkedList().middleNode(head1);
        //new LinkedList().create(head1);
        //new LinkedList().rotateRight(head1,3);
        //ListNode res = new LinkedList().reverseList(head1);
        //ListNode res = new LinkedList().reverseListIterate(head1);
        //new LinkedList().hasCycleUsingHashSet(head1);
        //new LinkedList().hasCycle(head1);
        //new LinkedList().detectCycle(head);
        //System.out.println("Length="+new LinkedList().lengthOfLoop(head));
        //ListNode res = new LinkedList().reverseListIterate(head, 2, 4);

    }
}

class ListNode{
    int data;
    ListNode next;
    ListNode(int data){
        this.data=data;
        this.next=null;
    }
}
class Node{
    int val;
    Node next;
    Node random;
    public Node(int val){
        this.val=val;
        this.next = null;
        this.random = null;
    }
}