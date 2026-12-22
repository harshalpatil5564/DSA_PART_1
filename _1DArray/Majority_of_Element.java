public class Majority_of_Element {
    public static void main(String[] args) {

        int arr[] = { 2, 2, 2, 4 };

        int maxCount = 0;
        int maxElement = 0;

        for (int i = 0; i < arr.length; i++) {

            int element = arr[i];
            int count = 0;
            if (element == count) {

            }

            if (count > maxCount) {
                maxCount = count;
                maxElement = element;

            }
        }

        System.out.println(maxElement);
    }
}