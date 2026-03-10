package Module07;

public class BinarySearch {
    public static int iterativeSearch(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] == target) return mid;
            else if (arr[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    public static int recursiveSearch(int[] arr, int low, int high, int target) {
        if (low > high) return -1;
        int mid = (low + high) / 2;
        if (arr[mid] == target) return mid;
        else if (arr[mid] < target) return recursiveSearch(arr, mid + 1, high, target);
        else return recursiveSearch(arr, low, mid - 1, target);
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9};
        System.out.println("Iterative: " + iterativeSearch(arr, 7));
        System.out.println("Recursive: " + recursiveSearch(arr, 0, arr.length - 1, 7));
    }
}
