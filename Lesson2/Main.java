/**
 * Types of variables
 */
public class Main {

  public static void main(String[] args) {
    // Primitive variables examples - int, double, char, boolean; they're stored in
    // the stack
    int numInt = 1;
    double numbDouble = 1.00;
    char characterChar = '1';
    boolean isBoolean = true; // or false;

    // Reference variables examples - String, arrays, objects; they're memory
    // addresses from the stack and are pointing to the heap
    String sentence = "this is a string";
    int[] numbers = { 1, 2, 3, 4 }; // primitive type arrays
    String[] arrayOfStrings = { "This", "is", "an", "array" }; // reference type array
  }
}
