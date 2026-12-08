import java.util.Scanner;
public class Digit {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter  a number:");
        int n=sc.nextInt();
        n=Math.abs(n);
        int count=0;
        if (n == 0) {
            count = 1;
        } else {
            while (n > 0) {
                count++;
                n = n / 10;
            }
        }
        System.out.println("digit count:"+count);

    }
}
