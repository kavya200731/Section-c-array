
public class MinLengthSubarray {

    public static int minLength(int[] arr, int k) {

        int left = 0;
        int sum = 0;

        int minLength = Integer.MAX_VALUE;

        for (int right = 0; right < arr.length; right++) {

            // Add current element
            sum += arr[right];

            // Shrink window while sum >= k
            while (sum >= k) {

                int length = right - left + 1;

                minLength = Math.min(minLength, length);

                // Remove left element
                sum -= arr[left];

                left++;
            }
        }

        // If no valid subarray exists
        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }

    public static void main(String[] args) {

        int[] arr = {2, 3, 1, 2, 4, 3};

        int k = 7;

        int result = minLength(arr, k);

        System.out.println("Minimum Length: " + result);
    }
}
