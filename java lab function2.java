import java.util.*
class node{
    int val;
    Node next;
    Node prev;
}
public class Main{
static void printBackward(Node head){
        Node tail=null;
        Node temp=head;

        while(temp.next!=null){
            temp=temp.prev;
            tail=temp;
             }
        Node temp1 = tail;
        while(temp1!=null){
            System.out.println(temp1.val+"<->")
            temp1=temp.prev;
        }
        System.out.prinln("null");
    }
}
    public static void main(String[args]){
        Node head = null, 
        tail=null;
        for(int i = 1;i<n;i++){
            Node newNode=new Node()
            newNode.next=null;newNode.prev=null;
            newNode.val=i*10;//first value will be 10.
            if(head==null){
                head=newNode;
                newNode.prev = prev;
                if(prev!=null){}
                prev.next = newNode;
                prev = newNode;
            }
            printBackward(head);
        }
    }
        

