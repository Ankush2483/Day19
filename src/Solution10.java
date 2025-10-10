public class Solution10 {
    public int findMin(int[]num){
        if(num.length==1){
            return 0;
        } else if (num[0]<num[num.length-1]){
            return num[0];
        }
        return 0;
    }
}
