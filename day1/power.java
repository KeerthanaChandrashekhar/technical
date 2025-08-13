import java.util.Scanner;

public class power {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the base and exponent");
    int p = sc.nextInt();
    int q = sc.nextInt();
    int result = 1;
    for ( int i=1; i<=q; i++){
        result *= p;
    }
    System.out.println(result);
    sc.close();
  }
}

