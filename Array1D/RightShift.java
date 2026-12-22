public class RightShift {

    public static void main(String[] args) {
        int arr[] = new int[8];
        int n = 5;
        arr[0] = 1;
        arr[1] = 2;
        arr[2] = 3;
        arr[3] = 4;
        arr[4] = 5;

        for (int i = n - 1; i > 0; i--) {
            arr[i] = arr[i - 1];
        }
        arr[0] = 0;
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
    }
}
