public class Solution2 {
    public int missingNumber(int []num){
        int range = num.length;
        int actualSum=(range*(range+1))/2;
        int currSum=0;
        for (int i=0;i<num.length;i++){
            currSum = currSum+num[i];
        }
        int ans = actualSum-currSum;
        return ans;
    }

    public static void main(String[] args) {
        Solution2 s2 = new Solution2();
        int[] numbers = {1,2, 3, 4, 0, 6};
        int missing = s2.missingNumber(numbers);
        System.out.println("missing number " +missing);
    }
}
