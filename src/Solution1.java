public class Solution1 {
    public int[]merge(int[]arr1,int[]arr) {
        int[] ans = new int[arr1.length + arr.length];
        int p1 = 0;
        int p2 = 0;
        int p3 = 0;
        while (p1 < arr.length || p2 < arr.length) {
            int val1 = p1 < arr1.length ? arr1[p1] : Integer.MAX_VALUE;
            int val2 = p2 < arr.length ? arr[p2] : Integer.MAX_VALUE;
            if (val1 < val2) {
                ans[p3] = val1;
                p1++;
            } else {
                ans[p3] = val2;
                p2++;

            }
            p3++;
        }
        return ans;
    }

}
