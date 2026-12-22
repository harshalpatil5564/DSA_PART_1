class Node {
    int top;
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }

}

public class StackUsingLinkedList {
    Node top;

    void inserttop(int data) {
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;

    }

    void deletNode() {
        Node temp = top;
        while (temp.next.next != null) {
            temp = temp.next;

        }
        temp.next = null;

    }

    void peekattop() {
      
        while (top != null) {
            System.out.println(top.data);
            break;
        }

    }

    void tarvse() {
        Node temp = top;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        StackUsingLinkedList stackll = new StackUsingLinkedList();
        stackll.inserttop(10);
        stackll.inserttop(20);
        stackll.inserttop(30);
        stackll.inserttop(40);
        stackll.deletNode();
        stackll.peekattop();
        stackll.tarvse();
    }
}
