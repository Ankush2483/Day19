import java.util.ArrayList;
import java.util.List;

public class ReverseInt {
    public List<Integer>addToArrayFrom(int[] num ,int k ){
        List<Integer> ans = new ArrayList<>();
        int p = num.length-1;
        int carry=0;
        while (p>=0|| k>0){
            int numval=0;
            if (p>=0){
                numval = num[p];
            }
            int d=k%10;
            int sum  =- numval+d+carry;
            int digit = sum%10;
            carry = sum/10;
            ans.add(digit);
            p--;
            k=k/10;

        }
        return ans;
    }

}
