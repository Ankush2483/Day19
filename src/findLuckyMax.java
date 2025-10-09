import java.util.Arrays;
import java.util.HashMap;

public class findLuckyMax {
    public int findLucky(int []arr){
        HashMap<Integer,Integer>hm=new HashMap<>();
        for (int ele : arr) {
            if (hm.containsKey(ele)) {
                hm.put(ele, hm.get(ele) + 1);
            } else {
                hm.put(ele, 1);
            }
        }
        int ans =-1;
        for (int key:hm.keySet()){
            if (hm.get(key)==key){
                ans=Math.max(ans,key);
            }
        }
        System.out.println(ans);
        return ans;

    }

    public static void main(String[] args) {
      findLuckyMax ff = new findLuckyMax();
      ff.findLucky(new int[]{2, 3, 4, 8, 7});
    }
}
