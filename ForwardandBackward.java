import java.util.Scanner;

class ForwardBackward {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        forward(arr, n);
        backward(arr, n);
    }

    static void forward(int[] arr, int n) {
        System.out.println("In Forward");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    static void backward(int[] arr, int n) {
        System.out.println("In Backward");

        for (int i = n - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}