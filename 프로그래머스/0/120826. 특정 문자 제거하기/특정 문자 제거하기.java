import java.lang.*;
import java.util.*;

class Solution {
    public String solution(String my_string, String letter) {
        char x = letter.charAt(0);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < my_string.length(); i++) {
            char c = my_string.charAt(i);
            if (c == x) {
                continue;
            }
            sb.append(c);
        }
        String answer = sb.toString();
        return answer;
    }
}