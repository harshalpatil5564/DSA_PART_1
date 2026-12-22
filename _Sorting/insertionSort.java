public class insertionSort {

    public static void main(String[] args) {
        int arr[] = { 8, 7, 3, 6 };
        int n = 4;
        for (int i = 1; i < arr.length; i++) {
            int current = arr[i];
            int j = i - 1;
            while (j >= 0 && current < arr[j]) {
                arr[j + 1] = arr[j];
                j--;

            }
            arr[j + 1] = current;
        }
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }

    }
}

// | Case | Time Complexity |
// | ------- | --------------- |
// | Best | O(n) |
// | Average | O(n²) |
// | Worst | O(n²) |
