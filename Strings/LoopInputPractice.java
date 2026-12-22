import java.util.Scanner;

public class LoopInputPractice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        int ans=0;
        while (t-- > 0) {
            int n = sc.nextInt();
            for(int i=0; i<n; i++){
 ans=n-20*i;
        }
    }
    System.out.println(ans);
    }
}
