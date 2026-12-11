
public class MedianArrays {

    public static double findMedian(int[] a, int[] b) {

        int n = a.length;
        int m = b.length;

        // Binary search on smaller array
        if (n > m) {
            return findMedian(b, a);
        }

        int low = 0;
        int high = n;

        while (low <= high) {

            int cut1 = (low + high) / 2;
            int cut2 = (n + m + 1) / 2 - cut1;

            int left1 = (cut1 == 0)
                    ? Integer.MIN_VALUE : a[cut1 - 1];

            int left2 = (cut2 == 0)
                    ? Integer.MIN_VALUE : b[cut2 - 1];

            int right1 = (cut1 == n)
                    ? Integer.MAX_VALUE : a[cut1];

            int right2 = (cut2 == m)
                    ? Integer.MAX_VALUE : b[cut2];

            if (left1 <= right2 && left2 <= right1) {

                if ((n + m) % 2 == 0) {

                    return ((double) Math.max(left1, left2)
                          + Math.min(right1, right2)) / 2;
                }

                return Math.max(left1, left2);
            }

            else if (left1 > right2) {

                high = cut1 - 1;

            } else {

                low = cut1 + 1;
            }
        }

        throw new IllegalArgumentException(
                "Arrays must be sorted");
    }

    public static void main(String[] args) {

        int[] arr1 = {1, 3};
        int[] arr2 = {2};

        double result = findMedian(arr1, arr2);

        System.out.println("Median: " + result);
    }
}
