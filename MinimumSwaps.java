
public class MinimumSwaps {

    public static int minSwaps(int[] arr, int k) {

        int n = arr.length;

        // Count elements <= k
        int good = 0;

        for (int num : arr) {

            if (num <= k) {
                good++;
            }
        }

        // If all elements are already good
        if (good <= 1) {
            return 0;
        }

        // Count bad elements in first window
        int bad = 0;

        for (int i = 0; i < good; i++) {

            if (arr[i] > k) {
                bad++;
            }
        }

        int minSwaps = bad;

        // Sliding window
        for (int i = good; i < n; i++) {

            // Remove outgoing element
            if (arr[i - good] > k) {
                bad--;
            }

            // Add incoming element
            if (arr[i] > k) {
                bad++;
            }

            minSwaps = Math.min(minSwaps, bad);
        }

        return minSwaps;
    }

    public static void main(String[] args) {

        int[] arr = {2, 1, 5, 6, 3};

        int k = 3;

        int result = minSwaps(arr, k);

        System.out.println("Minimum Swaps: " + result);
    }
}
