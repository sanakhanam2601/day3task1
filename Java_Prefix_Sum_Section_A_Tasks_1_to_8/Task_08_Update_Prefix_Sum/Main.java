public class Main {
    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8, 10};

        // Change the element at index 2 from 6 to 10
        arr[2] = 10;

        // Rebuild prefix sums after updating the array
        int[] prefix = new int[arr.length];
        prefix[0] = arr[0];

        for (int i = 1; i < arr.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        System.out.print("Updated Array: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        System.out.print("Updated Prefix Sum: ");
        for (int i = 0; i < prefix.length; i++) {
            System.out.print(prefix[i] + " ");
        }
        System.out.println();

        int L = 1;
        int R = 3;
        int sum = prefix[R] - prefix[L - 1];

        System.out.println("Updated range sum from " + L + " to " + R + " = " + sum);
    }
}