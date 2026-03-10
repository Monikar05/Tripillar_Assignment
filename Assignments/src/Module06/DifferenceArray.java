package Module06;

public class DifferenceArray {
    public static void applyUpdate(int[] diff, int l, int r, int val) {
        diff[l] += val;
        if (r + 1 < diff.length) diff[r + 1] -= val;
    }

    public static int[] buildArray(int[] diff) {
        int[] arr = new int[diff.length];
        arr[0] = diff[0];
        for (int i = 1; i < diff.length; i++) {
            arr[i] = arr[i - 1] + diff[i];
        }
        return arr;
    }

    public static void main(String[] args) {
        int n = 5;
        int[] diff = new int[n];
        applyUpdate(diff, 1, 3, 2);
        applyUpdate(diff, 2, 4, 1);
        int[] arr = buildArray(diff);
        for (int x : arr) System.out.print(x + " ");
    }
}
