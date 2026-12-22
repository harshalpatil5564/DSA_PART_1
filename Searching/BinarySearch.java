package Searching;

public class BinarySearch {
    public static void main(String[] args) {
        int arr[] = { 1, 2, -3, 4, 5, 6 };
        int low = 0;
        int target = 5;

        int high = arr.length - 1;
        int index = 0;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] == target) {
                index = mid;
                break;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        if (index == 0) {
            System.out.println("Element Not Found ");
        } else {
            System.out.println("Element found");
        }
    }
}
