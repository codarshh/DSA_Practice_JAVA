import java.util.Scanner;

public class countKthLast {

    public static void countLastSecondDigit(int num , int k) {

        if (num < 10) {
            System.out.println(0);
            return;
        }
          int digit =0;
          k=k-1;
          num = (int)(num/Math.pow(10,k));
          digit = num%10;
          // return digit;
        System.out.println(digit);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();
        int k = sc.nextInt();

        countLastSecondDigit(num,k);
    }
}