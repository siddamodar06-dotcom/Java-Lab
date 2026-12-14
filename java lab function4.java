import java.util.*
class node{
    int val;
    Node next;
    Node prev;
}
public class Main {
    static void insertEnd(Node head){
        //First find tail
        Node tail=null;
        Node temp=head;
        while(temp.next!=null)
        temp=temp.next;tail=temp;
    }
    //Now create a node
    Node newNode=new Node();
    newNode.next=null;newNode.prev=null;

    tail.next=newNode;
    newNode.prev=tail;
    tail=newNode;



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
        }
}
}