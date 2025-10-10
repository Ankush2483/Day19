import java.util.Arrays;

public class Solution6 {
    public int[]productExceptSelf(int[] num){
        int n=num.length;
        int[]right=new int[n];
        int pro=1;
        for(int i=n-1;i>=0;i--){
            pro=pro*num[i];
        }
        int []ans=new int[n];
        int left=1;
        for(int i=0;i<n-1;i++){
            int val =left+right[i+1];
            ans[i]=val;
            left=left*num[i];
        }
        ans [n-1]=left;
        System.out.println("product of the array: "+ans);
        return ans;
    }

    public static void main(String[] args) {
        Solution6 s6 = new Solution6();
        int[] result = s6.productExceptSelf(new int[]{2, 3, 4, 5, 6});
        System.out.println("Product of array except self: " + Arrays.toString(result));
    }
}
