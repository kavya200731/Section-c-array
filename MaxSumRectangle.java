
public class MaxSumRectangle {

    // Kadane's Algorithm
    public static int kadane(int[] arr) {

        int maxSum = arr[0];
        int currentSum = arr[0];

        for (int i = 1; i < arr.length; i++) {

            currentSum = Math.max(
                arr[i], currentSum + arr[i]
            );

            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }

    // Maximum Sum Rectangle
    public static int maxRectangle(int[][] matrix) {

        int rows = matrix.length;
        int cols = matrix[0].length;

        int maxSum = Integer.MIN_VALUE;

        for (int left = 0; left < cols; left++) {

            int[] temp = new int[rows];

            for (int right = left; right < cols; right++) {

                for (int i = 0; i < rows; i++) {
                    temp[i] += matrix[i][right];
                }

                int sum = kadane(temp);

                maxSum = Math.max(maxSum, sum);
            }
        }

        return maxSum;
    }

    public static void main(String[] args) {

        int[][] arr = {
            {1, 2, -1},
            {-3, 4, 5},
            {2, -1, 3}
        };

        int result = maxRectangle(arr);

        System.out.println("Maximum Sum: " + result);
    }
}
