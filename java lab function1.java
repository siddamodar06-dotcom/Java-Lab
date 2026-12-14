import java.util.*
class node{
    int val;
    Node next;
    Node prev;
}
public class Main {
    static void printForward(Node head){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.val+"<->");
            temp=temp.next;
        }
    }
        System.out.println(null);
}
public static void main(String[args]){
        Node head = null, 
        tail=null;
}
        for(int i = 1;i<n;i++){
            Node newNode=new Node()
            newNode.next=null;newNode.prev=null;
            newNode.val=i*10
            }//first value will be 10.
            if(head==null){
                head=newNode;
                newNode.prev = prev;
                if(prev!=null){}
                prev.next = newNode;
                prev = newNode;
            }
            printForward(head);