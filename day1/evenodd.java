import java.util.Scanner;
public class evenodd {
  public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter a number:");
      int num = sc.nextInt();
      boolean isEven = (num % 2 == 0);
      if (isEven) {
          System.out.println(num + " is even");
      } else {
          System.out.println(num + " is odd");
      }
        sc.close();
  }
}