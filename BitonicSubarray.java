
public class BitonicSubarray {

    public static int maxBitonicLength(int[] arr) {

        int n = arr.length;

        if (n == 0) {
            return 0;
        }

        int[] inc = new int[n];
        int[] dec = new int[n];

        // Initialize arrays
        for (int i = 0; i < n; i++) {
            inc[i] = 1;
            dec[i] = 1;
        }

        // Find increasing subarray lengths
        for (int i = 1; i < n; i++) {

            if (arr[i] > arr[i - 1]) {
                inc[i] = inc[i - 1] + 1;
            }
        }

        // Find decreasing subarray lengths
        for (int i = n - 2; i >= 0; i--) {

            if (arr[i] > arr[i + 1]) {
                dec[i] = dec[i + 1] + 1;
            }
        }

        // Find maximum bitonic length
        int maxLength = 1;

        for (int i = 0; i < n; i++) {

            int length = inc[i] + dec[i] - 1;

            maxLength = Math.max(maxLength, length);
        }

        return maxLength;
    }

    public static void main(String[] args) {

        int[] arr = {12, 4, 78, 90, 45, 23};

        int result = maxBitonicLength(arr);

        System.out.println("Maximum Length: " + result);
    }
}
