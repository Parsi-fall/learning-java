import java.util.Scanner;

public class Beec1010 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int A1 =  input.nextInt();
        int B1 = input.nextInt();
        double C1 = input.nextDouble();

        int A2 =  input.nextInt();
        int B2 = input.nextInt();
        double C2 = input.nextDouble();

        double D = (B1 * C1 + B2 * C2);
        System.out.printf("VALOR A PAGAR: R$ %.2f%n", D);
        input.close();
    }
}
