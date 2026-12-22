
public class PalindromeTwoPointer {

    public static void main(String[] args) {
        String str = "level";
        char[] ch = str.toCharArray();
        int left = 0;
        int right = ch.length - 1;
        while (left < right) {
            if (ch[left] != ch[right]) {
                System.out.println("False");
                return;
            }
            left++;

            right--;
        }
        System.out.println("True");

    }
}
