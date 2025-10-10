public class Solution8 {
    public int BinarySearch(int []num ,int target){
        int start=0;
        int end = num.length-1;
        while(start<=end){
            int mid =(start+end)/2;
            if(num[mid]==target){
                return mid;
            } else if (target>num[mid]) {
                start=mid+1;

            }
            else {
                end=mid-1;
            }
        }
        System.out.println(end);
        return end ;
    }

    public static void main(String[] args) {
        Solution8 s8 = new Solution8();
        s8.BinarySearch(new int[]{2, 9, 4, 0, 5, 11, 3},7);

    }
}
