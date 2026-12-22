
public class CheckSorted {

    public static void main(String[] args) {

        boolean sorted = true;

        int arr[] = { 1, 9, 6, 8 };

        for (int i = 0; i < arr.length - 1; i++) {

            if (arr[i] > arr[i + 1]) {
                sorted = false;

            }

        }
        if (sorted) {
            System.out.println("  Sorted");
        } else {
            System.out.println("  Not soreted");
        }

    }
}