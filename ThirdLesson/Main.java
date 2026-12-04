package LearnJava.ThirdLesson;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter your name: ");
    String name = scanner.nextLine();
    System.out.print("Enter your age: ");
    int age = scanner.nextInt();
    if (age >= 2) {
      System.out.println("Hello " + name + ", \n You told me you're " + age + " years old!");
    } else if (age == 1){
      
      System.out.println("Hello " + name + ", \n You told me you're " + age + " year old!");
    } else{
      System.err.println("Something went wrong!");
    }

    scanner.close();
  }
}
