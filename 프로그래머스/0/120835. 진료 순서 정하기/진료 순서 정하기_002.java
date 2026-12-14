import java.util.*;

class Solution {
    public int[] solution(int[] emergency) {
        int[] cnt = new int[101];
        for (int n : emergency) {
            cnt[n] += 1;
        }
        
        int j = 1;
        for (int i = 100; i > 0; i--) {
            if (cnt[i] > 0) {
                cnt[i] = j++;
            }
        }
        
        int[] answer = new int[emergency.length];
        for (int i = 0; i < emergency.length; i++) {
            answer[i] = cnt[emergency[i]];
        }
        
        
        return answer;
    }
}