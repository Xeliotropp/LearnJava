import java.util.Scanner;

/**
 * Compound interest calculator
 */
public class Main {

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    double principle;
    double rate;
    int TimesCompounded;
    int years;
    double amount;

    System.out.print("Enter the principle: ");
    principle = scanner.nextDouble();

    System.out.print("Enter the interest rate (in %): ");
    rate = scanner.nextDouble() / 100;

    System.out.print("Enter the number of times compounded per year: ");
    TimesCompounded = scanner.nextInt();

    System.out.print("Enter the number of years: ");
    years = scanner.nextInt();

    amount = principle * Math.pow(1 + rate / TimesCompounded, TimesCompounded * years);
    System.out.printf("The amount after %d years is: %,.2f€\n", years, amount);

    scanner.close();
  }
}
