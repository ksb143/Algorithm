import java.lang.*;

class Solution {
    public String solution(String my_string, int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < my_string.length(); i++) {
            char c = my_string.charAt(i);
            sb.repeat(c, n);
        }
        String answer = sb.toString();
        return answer;
    }
}