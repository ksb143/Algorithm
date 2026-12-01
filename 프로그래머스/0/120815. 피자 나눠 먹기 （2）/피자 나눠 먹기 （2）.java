class Solution {
    public int solution(int n) {
        int gcd = uclid(n, 6);
        int lcm = n * 6 / gcd;  // 6과 사람수에 대한 최소공배수를 구함
        int answer = lcm / 6;  // 최소공배수에서 6을 나누면 피자 판수가 나옴 
        return answer;
    }
    // 유클리드 호제법을 통해서 최대공약수를 구함
    public int uclid(int x, int y) {
        while (y != 0) {
            int r = x % y;
            x = y;
            y = r;
        }
        return x;
    }
}