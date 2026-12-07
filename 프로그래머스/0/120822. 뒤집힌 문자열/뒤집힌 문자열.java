import java.util.*;
import java.lang.*;

class Solution {
    public String solution(String my_string) {
        StringBuffer sb = new StringBuffer();
        for (int i = my_string.length() - 1; i >= 0 ; i--) {
            char c = my_string.charAt(i);
            sb.append(c);
        }
        
        String answer = sb.toString();
        return answer;
    }
}