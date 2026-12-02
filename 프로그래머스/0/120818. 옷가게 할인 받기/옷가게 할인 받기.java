import java.lang.*;

class Solution {
    public int solution(int price) {
        double x = 0;
        if (price < 100000) {
            x = price;
        } else if (price < 300000) {
            x = price * 0.95;
        } else if (price < 500000) {
            x = price * 0.9;
        } else {
            x = price * 0.8;
        }       
        
        int ans = (int) Math.floor(x);
        return ans;
    }
}