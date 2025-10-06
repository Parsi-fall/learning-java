import java.util.Scanner;

public class Beec1009 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String A = input.nextLine();
        double B = input.nextDouble();
        double C = input.nextDouble();
        double D = B + (C * 0.15);

        System.out.printf("TOTAL = R$ %.2f%n", D);
        input.close();
    }
}
