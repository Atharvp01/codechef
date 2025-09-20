import java.io.*;
import java.util.*;

class CakeMaking {
  public static void main(String[] args) throws java.lang.Exception {
    // your code goes here
    Scanner in = new Scanner(System.in);
    int a = in.nextInt();
    int b = in.nextInt();
    int count = 0;
    for (int i = 1; i <= a; i++) {
      for (int j = 1; j <= b; j++) {
        if (i != j) count++;
      }
    }
    System.out.println(count);
  }
}
