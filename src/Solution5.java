public class Solution5 {
    public int[] twoSum(int[] num, int target) {
        int[] ans = new int[2];
        int start = 0;
        int end = num.length - 1;
        while (start < end) {
            int sum = num[start] + num[end];
            if (sum == start + 1) {
                ans[1] = end + 1;
                return ans;
            } else if (sum > target) {
                end--;

            } else {
                start++;
            }

        }
        return ans;
    }

    public static void main(String[] args) {
        Solution5 s5 = new Solution5();
        int [] nums=s5.twoSum(new int[]{2, 3, 4, 5, 6},8);
        System.out.println("find index of target number: "+nums);
    }
}
