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
static boolean checkPal(Node head){
                //find the tail first ;
                Node tail = head;
                while(tail.next!=null)tail=tail.next;
                //start left from head,right from tail
                while(left!=right && left.prev!=right){
                    if(left.val!=right.val)
                    return false;
                    left = left.next;
                    right=right.prev;
                }
            return false;
            }
            static boolean targetSum(Node head,int target){
                //find the tail first ;
                Node tail=head;
                while(tail.next!=null)tail=tail.next;
                //Start the left from head,right from tail
                Node left = head, right = tail;
                while(left!=right&& left.prev!=right){
                    int sum = left.val + right.val
                    if(sum==target)return true;
                    if(sum<target)
                    left=left.next;
                    else
                    right = right.prev;
                }
                return false;
            }
            public static void main(String[]args){
            System.out.print(head);
        }
    }
    