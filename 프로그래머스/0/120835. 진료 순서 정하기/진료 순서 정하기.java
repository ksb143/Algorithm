import java.util.*;

class Solution {
    public int[] solution(int[] emergency) {
        int[] answer = new int[emergency.length];
        int[] temp = Arrays.copyOf(emergency, emergency.length);
        Arrays.sort(temp);
        for (int i = 0; i < emergency.length; i++) {
            for (int j = 0; j < emergency.length; j++) {
                if (emergency[i] == temp[j]) {
                    answer[i] = emergency.length - j;
                    break;
                }
            }
        }
        
        return answer;
    }
}