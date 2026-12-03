public class Main {
    public static void BuyAndSell(int[] arr) {
        int profit = 0;
        int maximum = 0;
        for(int i = 0; i < arr.length; i++) {
            for(int j = i + 1; j < arr.length; j++){
                if(arr[i] < arr[j]) {
                    profit = arr[j] - arr[i];
                }
                if(maximum < profit) {
                    maximum = profit;
                }
            }
        }
        System.out.println("Maximum profit: " + maximum);
    }
    static void main() {
        int[] prices = {7, 1, 5, 3, 6, 4};
        BuyAndSell(prices);
    }
}