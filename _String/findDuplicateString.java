
public class findDuplicateString {
    public static void main(String[] args) {
  

        String arr[] = { "S", "r", "S" };

    
        for (int i = 0; i < arr.length; i++) {

            // System.out.println(arr[i]);
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i].equals(arr[j])) {
                    System.out.println("Same");
                }

            }
        }
    }
}