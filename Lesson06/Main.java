import java.util.Scanner;

/**
 * Shopping cart
 */
public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    String item;
    System.out.print("Enter the name of the item: ");
    item = scanner.nextLine();

    double price;
    System.out.print("Enter the price of the item: ");
    price = scanner.nextDouble();

    int quantity;
    System.out.print("Enter the quantity of said item: ");
    quantity = scanner.nextInt();

    char currency = '€';

    double total = price * quantity;
    String totalStr = String.valueOf(total) + currency;
    System.out.println("You have bought " + quantity + " " + item + "(s).\n" + "Your total price is: " + totalStr);

    scanner.close();
  }
}
