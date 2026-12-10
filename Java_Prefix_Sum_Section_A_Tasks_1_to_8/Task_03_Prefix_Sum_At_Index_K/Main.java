public class Main {
    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8, 10};
        int K = 3;
        int sum = 0;

        for (int i = 0; i <= K; i++) {
            sum = sum + arr[i];
        }

        System.out.println("Prefix sum at index " + K + " = " + sum);
    }
}