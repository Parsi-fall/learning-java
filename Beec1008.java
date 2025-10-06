import java.util.Scanner;

public class Beec1008 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int A = input.nextInt();
        int B = input.nextInt();
        double C = input.nextDouble();
        double D = B * C;
        System.out.println("NUMBER = "+A);
        System.out.printf("SALARY = U$ %.2f%n",D);
        input.close();
    }
}
