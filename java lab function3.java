import java.util.*

class Node {
    int data;
    Node prev;
    Node next;

    Node(int data) {
        this.data = data;
        prev = null;
        next = null;
    }
}

public class Main {

    Node head = null;
    Node tail = null;

    // Insert at beginning
    void insertBeginning(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            tail = newNode;
        }
        else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

 
    
    // Print forward
    void display() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Main list = new Main();

        list.insertBeginning(20);
        list.insertBeginning(10);

        System.out.println("Doubly Linked List:");
        list.display();
    }
}
