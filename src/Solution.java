public class Solution {
    public int maxProduct(int[]num){
        int sMax=-1;
        int max=-1;
        for (int i=0;i<num.length;i++){
            if (max<num[i]){
                sMax=max;
                max=num[i];
            } else if (sMax<num[i]) {
                sMax=num[i];
            }
        }
        int ans =(max-1)*(sMax-1);
        return ans;
    }

}
