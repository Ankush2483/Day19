public class Question4 {
    public int numWaterBottles(int numBottles, int numExchange){
        int ans = numBottles;
        while (numBottles>=numExchange){
            int newBottles = numBottles/numExchange;
            int remBottles = numBottles%numExchange;

            ans = ans +numBottles;
            numBottles = newBottles+remBottles;
        }
        return ans;
    }

    public static void main(String[] args) {
        Question4 Iq= new Question4();
        System.out.println(Iq.numWaterBottles(15,4));
    }

}
