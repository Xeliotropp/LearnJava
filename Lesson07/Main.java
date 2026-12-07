import java.util.Scanner;

/**
 * If statements
 */
public class Main {

  public static void main(String[] args) {
    // write a program which checks if you're an adult to allow you to access certain sites

    String username;
    int age;
    boolean isAllowed = false;
    String message;

    Scanner scanner = new  Scanner(System.in);
    
    System.out.print("Enter your username: ");
    username = scanner.nextLine();
    System.out.print("Enter your age: ");
    age = scanner.nextInt();

    // if (age >= 18) {
    //   isAllowed = true;
    // }else{
    //   System.out.println("Access denied");
    // }
    // if (isAllowed) { // note: when a boolean is true, java doesn't need to use the == operator and we can just pass the variable
    //   System.out.println("Welcome, " + username + "!\nAccess granted");
    // }
    
    isAllowed = age >= 18;
    message = isAllowed ? "Welcome, " + username + "!\nAccess granted" : "Access denied";

    System.out.println(message);


    scanner.close();

  }
}
