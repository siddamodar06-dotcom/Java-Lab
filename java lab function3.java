import java.util.*
class node{
    int val;
    Node next;
    Node prev;
}
public class Main {
     
    static void insertBeg(Node head){
        //Insert a node at beginning
        //First create the node
        Node newNode = new Node();
        node.val=999;newNode.next=null;newNode.prev=null;
        //change the link
        newNode.next= head;
        head.prev=newNode;
        head=newNode;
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
        }
}
}