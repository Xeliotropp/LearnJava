import java.util.Scanner;

/**
 * Substrings
 */
public class Main {
  public static void main(String[] args) {
    
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter your email: ");
    String email = scanner.nextLine();
    //String username = email.substring(0, 7);
    //String domain = email.substring(8);
    String username; 
    String domain;   

    if (!email.contains("@")) {
      System.out.println("Error! Invalid email!");
    }else{
      username = email.substring(0, email.indexOf("@"));
      domain = email.substring(email.indexOf("@")+1);
      System.out.printf("Welcome, %s to %s!\nYour email is: %s\n", username, domain, email);
    }

    scanner.close();
  }
}
