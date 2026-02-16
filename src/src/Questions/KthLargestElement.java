package Questions;

import java.util.*;

public class KthLargestElement {
    public static void main(String[] args) {
        // kth Largest Element
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        PriorityQueue<Integer> q = new PriorityQueue<>();

        for (int i = 0; i < k; i++) {
            q.add(arr[i]);
        }

        for (int i = k; i < n; i++) {
            q.add(arr[i]);
            if (q.size() >= k) {
                q.poll();
            }
        }

        System.out.println(q.peek());
    }
}
