import java.util.Arrays;

public class Solution9 {
    public int[] RotateArray(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;
        while (start <= end) {
            int mid = (start + end) / 2;
            if (arr[mid] == target) {
                return new int[]{mid};
            } else if (target > arr[mid]) {
                start = mid + 1;

            } else {
                end = mid - 1;
            }
        }
        return new int[]{end};
    }

    public static void main(String[] args) {
        Solution9 s9 = new Solution9();
        int []result=s9.RotateArray(new int[]{2, 4, 5, 0, 7, 8, 4, 6},0);
        System.out.println(Arrays.toString(result));
    }
}
