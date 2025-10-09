public class Question3 {
    // check power of 2
    public static boolean Check() {
        int n =8;
        if (n<1){
            return false;
        } else if (n==1) {
            return true;
        }
        else{
            while (n%2==0){
                n = n/2; 
            }
            if (n==1){
                return true;
            }else {
                return false;
            }
        }
    }

    public static void main(String[] args) {
        Question3 IQ= new Question3();
        System.out.println(IQ.Check());
    }
}
