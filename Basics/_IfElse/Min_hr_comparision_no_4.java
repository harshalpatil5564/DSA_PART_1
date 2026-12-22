public class Min_hr_comparision_no_4 {
    public static void main(String[] args) {
        double first_hours = 1;
        double second_hours = 1;
        double min_of_first_hr = 3;
        double min_of_second_hr = 4;
        if (second_hours == first_hours) {
            System.out.println("Same Hours");
        } else if (first_hours > second_hours) {
            System.out.println("Second Hour Execute : " + second_hours + " hr" + " : " + min_of_second_hr + " min");
        }
        if (min_of_first_hr > min_of_second_hr) {
            System.out.println("Second Hour Execute : " + second_hours + " hr" + " : " + min_of_second_hr + " min");
        } else if (first_hours < second_hours) {
            System.out.println("First Hour Execute : " + first_hours + " hr" + "  : " + min_of_first_hr + " min");
        }
        if (min_of_first_hr < min_of_second_hr) {
            System.out.println("First Hour Execute : " + first_hours + " hr" + " : " + min_of_first_hr + " min");
        }
    }
}
