public class calculateworld {
    public static void main(String[] args) {
        String str = "Harshal Patil Heloo Harshal Patil";
        int count = 0;

        for (int i = 0; i < str.length(); i++) {
      
            if (str.charAt(i) != ' ') {

                if (i == 0 || str.charAt(i - 1) == ' ') {
                    count++;
                }
            }

        }
        System.out.println(count);

    }
}
