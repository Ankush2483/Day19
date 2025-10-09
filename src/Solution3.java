//remove a element an array
public class Solution3 {
    public int removeElement(int[]nums,int val){
        int ptr=0;
        for(int i = 0;i<nums.length;i++){
            if(nums[i]!=val){
                nums[ptr]=nums[i];
                ptr++;
            }
        }
        return ptr;
    }

    public static void main(String[] args) {
        Solution3 s3 = new Solution3();
        int remove=s3.removeElement(new int[]{2, 3, 4, 5, 6},4);
        System.out.println("Remove element: "+remove);


    }


}
