
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class SinglyLinkedList {

    Node head;

    void insertAtbeggining(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }
 
    void insertatEnd(int data) {
        Node temp = head;
        Node newNode = new Node(data);
        while (temp.next != null) { 
            temp = temp.next;
        }
        temp.next = newNode;
    }

    void deletatEnd() {
        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;
    }

    void deletatfirst() {
        if (head != null) {
            head = head.next;
        }
    }

    void insertatpos(int data, int pos) {
        Node temp = head;
        Node newNode = new Node(data);
        for (int i = 1; i < pos - 1; i++) {
            temp = temp.next;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }

    void reverselist() {

        Node prev = null;
        Node current = head;
        Node next = null;
        while (current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next; 
        }
        head = prev;
    }
    // Delete At Position

    void deletAtposition(int pos) {
        // Node newNode= new Node(0)

        Node temp = head;
        for (int i = 1; i < pos - 1; i++) {

            temp = temp.next;
        }
        temp.next = temp.next.next;
    }

    void findMiddle() {

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        System.out.println("Middle Node = " + slow.data);
    }

    void detectCycle() {

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                System.out.println("Cycle Found");
                return;
            }
        }

        System.out.println("No Cycle");
    }

    void display() {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();
        list.insertAtbeggining(10);
        list.insertAtbeggining(20);
        list.insertAtbeggining(30);
        list.insertAtbeggining(40);
        list.insertAtbeggining(50);
        list.insertAtbeggining(60);
        list.insertAtbeggining(70);
        list.insertatEnd(80);
        list.deletatEnd();
        list.deletatfirst();
        list.insertatpos(90, 5);
        list.reverselist();
        list.deletAtposition(5);
        list.display();

    }
}