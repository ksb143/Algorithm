class Solution {
    public int solution(int n, int k) {
        int service = n / 10;
        k = Math.max(k - service, 0);
        
        int answer = 12000 * n + k * 2000;
        return answer;
    }
}