import java.util.Arrays;

public class Question5 {
    // sum of tow specific number both are sum as expected output
    public int[] twoSum(int[]num,int target){
        int []ans = new int[2];
        for (int i=0;i< num.length;i++){
            for (int j=i+1;j<num.length;j++){
                if (num[i]+num[j]==target){
                    ans[0]=i;
                    ans[1]=j;
                    break;
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Question5 tSum= new Question5();
        System.out.println(Arrays.toString(tSum.twoSum(new int[]{2, 4, 1, 6}, 6)));
    }

}
