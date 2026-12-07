import java.util.Scanner;

/**
 * Arithmetics
 */
public class Main {

  public static void main(String[] args) {
    double x;
    double y;

    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter the value of x: ");
    x = scanner.nextDouble();
    System.out.print("Enter the value of y: ");
    y = scanner.nextDouble();

    double sum = x + y;
    double subtraction = x - y;
    double multiplication = x * y;
    double division = x / y;
    double modulo = x % y; // to check if a number is divisible by another, i.e. if it's even or not;
                           // there's also ++ operator which increments values by 1;
                           // += which increments values by whatever is after the equals sign;

    System.out.println("sum " + sum + ", subtraction " + subtraction + ", multiplication " + multiplication
        + ", division " + division + " modulo " + modulo);
    scanner.close();
  }
}
