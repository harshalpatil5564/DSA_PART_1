
public class CountCapitalLetters {
    public static void main(String[] args) {
        String str = "JAva Programing ";
        int count = 0;
        int i = 0;
        while (i < str.length()) {
            char ch = str.charAt(i);
            if (ch >= 'A' && 'Z' >= ch) {
                count++;
            }
            i++;
        }
        System.out.println(count);
    }
}
