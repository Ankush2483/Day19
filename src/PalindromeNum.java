public class PalindromeNum {
    // Check  PalindromeNum  number
    int x =121;
    int n=x;
    public boolean revNum(){
        if (n<0){
            return false;
        }
        int revNum =0;
        while (n>0){
            int d =n%10;
            revNum = revNum*10+d;
            n = n/10;
        }
        if (revNum==x){
            return true;
        }
        else {
            return false;
        }
    }

    public static void main(String[] args) {
        PalindromeNum p= new PalindromeNum();
        System.out.println(p.revNum());
    }
}
