
public class Countinversions {

    // Merge Sort
    public static long mergeSort(int[] arr, int left, int right) {

        long count = 0;

        if (left < right) {

            int mid = left + (right - left) / 2;

            count += mergeSort(arr, left, mid);

            count += mergeSort(arr, mid + 1, right);

            count += merge(arr, left, mid, right);
        }

        return count;
    }

    // Merge two sorted halves and count inversions
    public static long merge(int[] arr, int left, int mid, int right) {

        int[] temp = new int[right - left + 1];

        int i = left;
        int j = mid + 1;
        int k = 0;

        long count = 0;

        while (i <= mid && j <= right) {

            if (arr[i] <= arr[j]) {

                temp[k++] = arr[i++];

            } else {

                temp[k++] = arr[j++];

                count += mid - i + 1;
            }
        }

        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        while (j <= right) {
            temp[k++] = arr[j++];
        }

        // Copy sorted elements back
        for (int x = 0; x < temp.length; x++) {
            arr[left + x] = temp[x];
        }

        return count;
    }

    public static void main(String[] args) {

        int[] arr = {2, 4, 1, 3, 5};

        long result = mergeSort(arr, 0, arr.length - 1);

        System.out.println("Total Inversions: " + result);
    }
}
