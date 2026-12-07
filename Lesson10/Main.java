/**
 * Formated printing
 */
public class Main {

  public static void main(String[] args) {

    String name = "Ivan";
    char firstLetter = 'I';
    int age = 12;
    double height = 1.60;
    boolean isStudent = true;

    System.out.printf(
        "Hello, %s\nYour name starts with %c\nYou are %d years old\nYou're %.2f m tall\nAnd it's %b that you're a student\n",
        name,
        firstLetter, age, height, isStudent);

    double price1 = 990000000;
    double price2 = 100.15;
    double price3 = -54.01;

    System.out.printf("%+.2f\n%,.2f\n% .2f\n%(.2f\n% .2f", price1, price1, price2, price3, price3);

    int id1 = 1;
    int id2 = 12;
    int id3 = 123;
    int id4 = 1234;
    System.out.printf("%04d\n%04d\n%04d\n%04d\n", id1, id2, id3, id4);
    System.out.printf("%4d\n%4d\n%4d\n%4d\n", id1, id2, id3, id4);
    System.out.printf("%-4d\n%-4d\n%-4d\n%-4d\n", id1, id2, id3, id4);
  }
}
