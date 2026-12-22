
public class PrintStringCharacters {
    public static void main(String[] args) {
        String s = "123";
        char ch[] = s.toCharArray();
        for (int i = 0; i < s.length(); i++) {

            System.out.print(ch[i]);
        }

    }
}
