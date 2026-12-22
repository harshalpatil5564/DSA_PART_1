
public class RemoveNumbers {
    public static void main(String[] args) {
        String str = "Java123";
        int i = 0;

        while (i < str.length()) {
            char ch = str.charAt(i);
            if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {

                System.out.print(ch);
            }

            i++;
        }

    }
}
