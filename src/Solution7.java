public class Solution7 {
    public int MaxAscendingSum(int []num){
        int max =num[0];
        int currMax=num[0];
        for (int i = 1;i<num.length;i++){
            if (num[i-1]<num[i]){
                currMax=currMax+num[i];
            }
            else {
                max=Math.max(max,currMax);
                currMax=num[i];
            }
        }
        max=Math.max(max,currMax);
        System.out.println(max);
        return max;
    }

    public static void main(String[] args) {
        Solution7 s7 = new Solution7();
        s7.MaxAscendingSum(new int[]{3, 5, 6, 2, 4, 5, 9});
    }
}
