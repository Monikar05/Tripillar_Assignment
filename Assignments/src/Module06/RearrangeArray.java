package Module06;

public class RearrangeArray {
    public static void rearrange(int[] arr) {
        int n = arr.length;
        int evenIndex = 0, oddIndex = 1;
        while (evenIndex < n && oddIndex < n) {
            if (arr[evenIndex] % 2 == 0) evenIndex += 2;
            else if (arr[oddIndex] % 2 == 1) oddIndex += 2;
            else {
                int temp = arr[evenIndex];
                arr[evenIndex] = arr[oddIndex];
                arr[oddIndex] = temp;
                evenIndex += 2;
                oddIndex += 2;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {3, 6, 4, 5, 7, 2};
        rearrange(arr);
        for (int x : arr) System.out.print(x + " ");
    }
}