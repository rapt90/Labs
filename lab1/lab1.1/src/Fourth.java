import java.util.Scanner;

public class Fourth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long factorial = 1;
        System.out.println("enter number: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            factorial*=i;
        }
        System.out.println("factorial is equal " + factorial);
    }
}
