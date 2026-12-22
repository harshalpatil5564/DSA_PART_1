public class Order_of_Three_number_no_6 {

    public static void main(String[] args) {
        int a = 490;
        int b = 38;
        int c = 200;
        if (a == b && b == c && c == a) {
            System.out.println("Same");
        } else if (a > b && b < c) {

            System.out.println("Unorder");
        } else if (b > a && c < b) {
            System.out.println("Unorder");
        }
        if ((a < c && b < c)) {
            System.out.println("Incresing");

        } else if (a > b && b > c) {
            System.out.println("Decaresing");
        }

    }
}