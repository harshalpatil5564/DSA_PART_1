
public class SecondLargestAtEvenIndex {

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4,7};
       int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (int i =0; i < arr.length; i++) {
            if (i % 2 == 0) {
                if (arr[i] > largest) {
                    second = largest;
                    largest = arr[i];
                } else if (arr[i] > second && arr[i] != largest) {
                    second = arr[i];
                }

            }

        }
        System.out.println(second);

    }
}
