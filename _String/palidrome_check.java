public class palidrome_check {
    public static void main(String[] args) {
        String name = "abcta";

        for (int i = name.length() - 1, j = 0; i >= 0; i--, j++) {
            char s = name.charAt(i);
            char s1 = name.charAt(j);
            if (s != s1) {
                System.out.println("no");
                return;
            } else {
                System.out.println("Yes");
            }
        }

    }
}
