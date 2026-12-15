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
        static Node reverseDLL(Node head){
                Node curr=head, prevNode = null;
                while(curr!=null){
                    if(curr.next!=null)head = curr;
                    Node nextNode = curr.next;
                    curr.next = prev;
                    curr.prev = nextNode;
                    prevNode = curr;
                    curr = nextNode;
                }

                return head;
            }
            public static void main(String[]args){
            System.out.print(head);
        }
    }
    
           