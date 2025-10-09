public class Solution4 {
    public int[]SortedSquare(int[]num){
        int[]ans= new int[num.length];
        int start=0;
        int end  = num.length-1;
        int ptr = ans.length-1;
        while (start<=end){
            int ss=num[start]*num[start];
            int es=num[end]*num[end];
            if (ss>es){
                ans[ptr]=ss;
                start++;
            }
            else {
                ans[ptr]=es;
                end--;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Solution4 s4 = new Solution4();
        int[] SortS=s4.SortedSquare(new int[]{2, 3, 4, 5, 6});
        System.out.println();
    }

}
