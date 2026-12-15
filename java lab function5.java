import java.util.*;


     class Node {
        int val;
        Node next;
        Node prev;

        Node(int val) {
            this.data = val;
            this.next = null;
            this.prev = null;
        }
    }
    public class Main{ 

    public void insertAfterK(Node head) {
        Node temp=head;
        int count=1;
        while(count<k){
            temp=temp.next;

            //create the node
            Node curr=new Node();
            cur.next=null;
            cur.prev=null;
            cur.val=999;

            //you have to insert a node after temp node
            Node nextNode=temp.prev;
            Node prevNode=temp;
            curr.prev=prevNode;
            curr.next=nextNode;
            if(prevNode!=null){
                prevNode.next=curr;
               
            }
            if(nextNode!=null){
                nextNode.prev=curr;

            }
            return head;
        }
        static Node deleteAfterK(Node head,int k){

            Node temp = head;int count = 1;
            if(k==0){//case for the head node delete
            if(head.next==null)
            return null;
            head.next.prev = null;
            return head.next;
            }
            //find the kth node
            while(temp!=null && count++<k)temp = temp.next;
            //if temp is last node there is no node to delete after
            if(temp.next==null)return head;
            Node nextNode=temp.next.next;
            temp.next = newNode;
            nextNode.prev= temp;
            return head;
            }
            public static void main(String[]args){
            System.out.print(head);
        }
    }
    }