public class FirstNonRepeatingChar {

    public static void main(String[] args) {
        String s = "earsyal";
        boolean flag = true;

        for (int i = 0; i < s.length(); i++) {
            for (int j = i + 1; j < s.length() - 1; j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    flag = false;
                    break;
                }

            }
            if (flag) {
                System.out.println(s.charAt(i));
                break;
            }
        }

    }
}