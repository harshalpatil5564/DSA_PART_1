
public class CountSpaces {
    public static void main(String[] args) {
        String str = "JAva Programing Better";
        int count = 0;
        int i = 0;
        while (i < str.length()) {
            char ch = str.charAt(i);
            if (ch == ' ') {
                count++;
            }
            i++;

        }
        System.out.println(count);
    }
}
