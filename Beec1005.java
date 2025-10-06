import java.util.Scanner;

public class Beec1005 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double a = input.nextDouble();
        double b = input.nextDouble();

        double MEDIA = (a * 3.5 + b * 7.5)/11.0;

        System.out.printf("MEDIA = %.5f%n", MEDIA);

        input.close();
    }
}
