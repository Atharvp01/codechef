import java.util.*;

class BrickComparisions {
  public static void main(String[] args) throws java.lang.Exception {
    // your code goes here
    Scanner in = new Scanner(System.in);
    int t = in.nextInt();
    while (t-- > 0) {
      int n = in.nextInt();
      int[] arr = new int[n];
      for (int i = 0; i < n; i++) {
        arr[i] = in.nextInt();
      }
      int maxNum = arr[0];
      int index = 0;
      for (int i = 0; i < n; i++) {
        if (arr[i] > maxNum) {
          maxNum = arr[i];
          index = i + 1;
        }
      }
      System.out.println(index);
    }
    in.close();
  }
}
