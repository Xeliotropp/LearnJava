package Lesson12;

import java.util.Scanner;

/**
 * Nested if statements
 */
public class Main {

  public static void main(String[] args) {
    boolean isStudent = false;
    boolean isSenior = false;
    float price = 9.99f;
    double discount;
    int age;
    boolean answer;
    Scanner scanner = new Scanner(System.in);

    System.out.print("Are you a student? (true or false): ");
    answer = scanner.nextBoolean();
    System.out.print("Enter your age: ");
    age = scanner.nextInt();

    if (answer) {
      isStudent = true;
    }
    if (age >= 60) {
      isSenior = true;
    }

    if (isStudent) {
      discount = 10.0;
      price -= price * discount / 100;
      if (isSenior) {
        discount = 30;
      }
    } else {
      if (isSenior) {
        discount = 20;
      }
      discount = 0;
    }

    price -= price * discount / 100;
    System.out.printf("You get a discount of %.2f percent\n", discount);
    System.out.printf("The price of the ticket is %.2f€\n", price);

    scanner.close();
  }
}
