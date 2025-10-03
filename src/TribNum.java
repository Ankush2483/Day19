public class TribNum {
    public int trib(int n) {
        if (n==0){
            return 0;
        } else if (n==1 && n==2) {
            return 1;
        }
        int firstTrib=0;
        int secondTrib=1;
        int thirdTrib=1;

        for (int i = 1;i<=n;i++){
            int fourthTrib = firstTrib+secondTrib+thirdTrib;
            firstTrib = secondTrib;
            secondTrib=thirdTrib;
            thirdTrib=firstTrib;
        }
        return thirdTrib;
    }

    public static void main(String[] args) {
        TribNum tri = new TribNum();
        System.out.println(tri.trib(7));
    }

}
