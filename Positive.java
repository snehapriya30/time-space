import java.util.Scanner;
public class Positive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        boolean positive = true;
        for (int i = 0; i < n; i++) {
            if (arr[i] <= 0) {
                positive = false;
                break;
            }
        }
        if (positive) {
            System.out.println("All elements are positive");
        } else {
            System.out.println("Not all elements are positive");
        }
    }
}
