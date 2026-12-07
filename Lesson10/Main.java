/**
 * Formated printing
 */
public class Main {

  public static void main(String[] args) {
    /**
      printf() - formatted printing
      "%[arg$][flags][width][.precision]conversion"
      -----------------------------------------------------------------------------------------------------------------
      arg$: (optional) a number followed by a dollar sign which indicates which of
      the following arguments to use
      arguments start at 1, this can be replaced with a less-than symbol which
      specifies that the argument from the
      previous placeholder should be used
      -----------------------------------------------------------------------------------------------------------------
      flags: (optional)
      + = outputs a plus
      , = comman grouping separator
      ( = negative numbers are enclosed in ()
      space = displays a minus if negative, space if positive
      -----------------------------------------------------------------------------------------------------------------
      width
      0 = zero padding
      number = right justfied padding
      negative number = left justfied padding
      -----------------------------------------------------------------------------------------------------------------
      .precision: specifies how many symbols after the decimal point to be written
      out, for example: %.2f will show two
      character after the decimal point
      -----------------------------------------------------------------------------------------------------------------
      conversion: (required) it specifies the data type of the argument
      %s - string
      %d - integer
      %c - character
      %f - double
      %b - boolean
      
      
      NOTE: When using printf() it won't add a new line, you should do it yourself
      by using \n at the end of a sentence.
     */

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
    System.out.printf("%04d\n%04d\n%04d\n%04d", id1, id2, id3, id4);
  }
}
