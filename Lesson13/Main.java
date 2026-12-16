/**
 * String operations
 */
public class Main {

  public static void main(String[] args) {
    String name = "Svetoslav";

    int length = name.length();
    char letter = name.charAt(5);
    int index = name.indexOf("v");
    int lastIndex = name.lastIndexOf("v");

    System.out.println(index);
  }
}
