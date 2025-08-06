import java.io.*;
import java.util.*;

class MakeCat {
  public static void main(String[] args) throws java.lang.Exception {
    // your code goes here

    Scanner in = new Scanner(System.in);
    String str = in.next();
    Boolean isCat = false;
    for (int i = 0; i < str.length(); i++) {
      if (str.charAt(i) == 'c' || str.charAt(i) == 'a' || str.charAt(i) == 't') isCat = true;
      else {
        isCat = false;
        break;
      }
    }
    System.out.println(isCat ? "yes" : "no");
  }
}
