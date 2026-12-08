import java.util.Scanner;
public class Product {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter  a number:");
        int n=sc.nextInt();
        n=Math.abs(n);
        int Product=1;
        if (n == 0) {
            Product = 0;
        } else {
            while (n > 0) {
                int digit=n%10;
                Product=Product*digit;
                n = n / 10;
            }
        }
        System.out.println("digit product:"+Product);

    }
}
