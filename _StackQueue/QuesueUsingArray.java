
public class QuesueUsingArray {

    int rear;
    int front;
    int arr[];
    int capacity;
    int size;

    QuesueUsingArray(int size) {
        front = -1;
        rear = -1;
        arr = new int[size];
    }

    void insert(int data) {
        if (front == arr.length - 1) {
            System.out.println("Full");
        }
        if (front == -1) {
            front = 0;
        }
        rear++;
        arr[rear] = data;
    }

    void delet() {
        if (front == -1 || front > rear) {
            System.out.println("Not can delet");

        }
        front++;
    }

    void tarvse() {
        for (int i = front; i <= rear; i++) {
            System.out.println(arr[i]);
        }
    }

    public static void main(String[] args) {
        QuesueUsingArray qunue = new QuesueUsingArray(6);
        qunue.insert(10);
        qunue.insert(20);
        qunue.delet();
        qunue.tarvse();
    }
}
