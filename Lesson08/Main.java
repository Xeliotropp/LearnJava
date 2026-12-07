import java.util.Random;

/**
 * Random generator
 */
public class Main {

  public static void main(String[] args) {
    Random random = new Random();

    int number;
    number = random.nextInt(1, 6); // the first number is inclusive, the second is exclusive
                                   // in other words, if we have written 1,6 as in the example
                                   // the only possible numbers are 1 through 5 

    boolean isHeads;
    isHeads = random.nextBoolean(); // we can use random booleans values too!
    if (isHeads) {
      System.out.println("heads");
    }else{
      System.out.println("tails");
    }
  }
}
