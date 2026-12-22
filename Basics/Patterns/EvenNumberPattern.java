public class EvenNumberPattern {
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {

            System.out.println();
            for (int j = i; j < 10; j++) {
                if (j % 2 == 0)
                    System.out.print(j);
            }

        }
    }
}
