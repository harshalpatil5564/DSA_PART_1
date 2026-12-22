import java.util.Scanner;

public class RomanToInteger {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("LENGTH");
        int lengthofnumber = sc.nextInt();
        int sum = 0;
        for (int i = 0; i < lengthofnumber; i++) {
            String ch = sc.next();
            if (ch.equals("I")) {
                sum += 1;
            }             //MCMXCVI"
            if (ch.equals("II")) {
                sum += 2;
            }
            if (ch.equals("III")) {
                sum += 3;
            }
            if (ch.equals("IV")) {
                sum += 4;
            }
            if (ch.equals("V")) {
                sum += 5;
            }
            if (ch.equals("VI")) {
                sum += 6;
            }
            if (ch.equals("VII")) {
                sum += 7;
            }
            if (ch.equals("VIII")) {
                sum += 8;
            }
            if (ch.equals("IX")) {
                sum += 9;
            }
            if (ch.equals("X")) {
                sum += 10;
            }
            if (ch.equals("L")) {
                sum += 50;
            }
            if (ch.equals("C")) {
                sum += 100;
            }
            if(ch.equals("M")){
                sum+=1000;
            }
             if(ch.equals("D")){
                sum+=500;
            }
        }
        System.out.println(sum);

    }
}
