import java.util.Scanner;
public class SumAverageMinimumMaximum {
    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.err.println("enter the array");
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int sum = 0;
        int min = arr[0];
        int max = arr[0];

        for (int i = 0; i < n; i++) {

            sum = sum + arr[i];

            if (arr[i] < min) {
                min = arr[i];
            }

            if (arr[i] > max) {
                max = arr[i];
            }
        }

        double average = (double) sum / n;

        System.out.println("Sum = " + sum);
        System.out.println("Average = " + average);
        System.out.println("Maximum = " + max);
        System.out.println("Minimum = " + min);
    }

    
}
