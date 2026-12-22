public class Nearest_multiple_of_10_no_5 {

    public static void main(String[] args) {

        int Number = 21;
        int Remaning_Number = Number % 10;

        System.out.println("The Number " + Number + " of multiple are : ");
        if (Number % 10 == 0) {
            System.out.println(Number);
        }
        if (Remaning_Number >= 5) {
            System.out.println("Nearest multiple  " + (Number + 10 - Remaning_Number));
        }

        if (Remaning_Number <= 5) {

            System.out.println("Nearest multiple  " + (Number - Remaning_Number));

        }
        int Longest_multiple = Number + (10 - Number % 10);
        System.out.println("Longest Multiple " + Longest_multiple);
    }
}
