import java.util.Scanner;

/**
 * Hypothenuse
 */
public class Hypothenuse {

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    double a;
    double b;
    double c;

    System.out.print("Enter the value of side A: ");
    a = scanner.nextDouble();

    System.out.print("Enter the value of side B: ");
    b = scanner.nextDouble();

    c = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
    System.out.println("The hypothenuse C is: " + c + "cm");
    scanner.close();
  }

}
