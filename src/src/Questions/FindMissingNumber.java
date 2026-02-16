package Questions;

public class FindMissingNumber {
    public static void main(String[] args) {
        int[] arr = { 1, 3, 4, 5, 6 };
        int low = 0;
        int high = 4;

        int diff = arr[0] - 0;
        
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if ((arr[mid] - mid) != diff) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        
        System.out.println(arr[high] + 1);
    }
}
