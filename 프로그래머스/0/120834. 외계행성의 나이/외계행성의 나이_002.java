import java.lang.*;

class Solution {
    public String solution(int age) {
        StringBuilder sb = new StringBuilder();
        while (age != 0) {
            char c = (char) (age % 10 + 'a');
            sb.insert(0, c);
            age = age / 10;
        }
        String answer = sb.toString();
        return answer;
    }
}