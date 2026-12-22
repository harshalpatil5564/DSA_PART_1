public class Rotation_String {
    public static void main(String[] args) {

        /* LEFT ROTATION */

        String s1 = "abacd";

        String last = "" + s1.charAt(0);
        char c[] = s1.toCharArray();
        for (int i = 0; i < s1.length() - 1; i++) {
            c[i] = c[i + 1];
        }
        c[s1.length() - 1] = last.charAt(0);
        s1 = new String(c);
        System.out.println(s1);

        /* RIGHT ROTATION */

        String s = "abacd";

        String last1 = "" + s.charAt(s.length() - 1);
        char c1[] = s.toCharArray();
        for (int i = s.length() - 1; i > 0; i--) {
            c1[i] = c1[i - 1];
        }
        c1[0] = last1.charAt(0);
        s = new String(c1);
        System.out.println(s);
    }
}
