import java.util.Scanner;

/**
 * Game of Mad libs
 */
public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    String adjective1;
    String noun1;
    String adjective2;
    String verb1;
    String adjective3;

    System.out.print("Enter an adjective (description): ");
    adjective1 = scanner.nextLine();
    System.out.print("Enter a noun (animal or person): ");
    noun1 = scanner.nextLine();
    System.out.print("Enter an adjective (description): ");
    adjective2 = scanner.nextLine();
    System.out.print("Enter a verb ending with an -ing (action): ");
    verb1 = scanner.nextLine();
    System.out.print("Enter an adjective (description): ");
    adjective3 = scanner.nextLine();

    System.out.println("Today I went to a " + adjective1 + " zoo.\nIn one of the exhibits I saw a " + noun1 + ".\n"
        + noun1 + " was " + adjective2 + " and " + verb1 + "!\nI was " + adjective3 + ".");

    scanner.close();
  }
}
