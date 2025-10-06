import java.util.Scanner;

public class Beec1006 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double a = input.nextDouble();
        double b = input.nextDouble();
        double c = input.nextDouble();

        double MEDIA = (a * 2 + b * 3 + c * 5) / 10;

        System.out.print("MEDIA = "+MEDIA);
    }
}

//import java.util.Scanner;
//import java.util.Locale;
//public class Main {
//    public static void main(String[] args) {
//        Locale.setDefault(Locale.US);
//        Scanner sc = new Scanner(System.in);
//        double A = sc.nextDouble();
//        double B = sc.nextDouble();
//        double C = sc.nextDouble();
//        double MEDIA = (A * 2.0 + B * 3.0 + C * 5.0) / 10.0;
//        System.out.println("MEDIA = " + MEDIA);
//        sc.close();
//    }
//}