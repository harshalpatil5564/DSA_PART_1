
class Node {
    Node next;
    Node prev;
    int data;

    Node(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }

}

public class DoublyLinkedList {
    Node head;
    Node tail;

    void insertAtbeggining(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        }
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }

    void display() {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();
        list.insertAtbeggining(10);
        list.insertAtbeggining(20);
        list.insertAtbeggining(20);
        list.insertAtbeggining(20);
        list.display();
    }
}
