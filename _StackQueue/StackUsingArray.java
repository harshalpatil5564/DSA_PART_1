
public class StackUsingArray {
    int top;
    int capacity;
    int size;
    int arr[];

    StackUsingArray(int size) {
        arr = new int[size];
        top = -1;
        capacity = size;
    }

    void push(int data) {

        if (size == capacity - 1) {
            return;
        }
        top++;
        arr[top] = data;
    }

    void pop() {

        if (top == -1) {
            return;
        }
        top--;

    }

    int peek() {

        if (top == -1) {
            System.out.println("");
        }
        return arr[top];

    }

    void tarvse() {
        for (int i = top; i >= 0; i--) {
            System.out.println(arr[i]);
        }
    }

    public static void main(String[] args) {
        StackUsingArray stack = new StackUsingArray(6);
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.pop();
        System.out.println(stack.peek());
        stack.tarvse();
    }
}
