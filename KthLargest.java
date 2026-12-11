
import java.util.PriorityQueue;

public class KthLargest {

    public static int findKthLargest(int[] arr, int k) {

        if (k < 1 || k > arr.length) {
            throw new IllegalArgumentException("Invalid K value");
        }

        // Create Min Heap
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int num : arr) {

            pq.add(num);

            // Keep only K largest elements
            if (pq.size() > k) {
                pq.poll();
            }
        }

        return pq.peek();
    }

    public static void main(String[] args) {

        int[] arr = {7, 10, 4, 3, 20, 15};

        int k = 3;

        int result = findKthLargest(arr, k);

        System.out.println("Kth Largest: " + result);
    }
}
