import java.util.Scanner;

public class Beec1011 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double R = input.nextDouble();
        double Pi = 3.1459;
        double C = (4.0 / 3.0) * Pi * Math.pow(R, 3);
        System.out.printf("VOLUME = %.3f%n", C);
        input.close();
    }
}
