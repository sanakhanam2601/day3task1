public class Main {
    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8, 10};
        int K = 2;
        int sum = 0;

        for (int i = K; i < arr.length; i++) {
            sum = sum + arr[i];
        }

        System.out.println("Suffix sum at index " + K + " = " + sum);
    }
}