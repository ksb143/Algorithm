class Solution {
    public int solution(int[] array) {
        // count 안에 나온 숫자만큼 해당 인덱스에 숫자 더하기
        int[] count = new int[1000];
        for (int num : array) {
            count[num] += 1;
        }
        // 가장 많은 최빈값이 나오는 경우 찾기
        int maxVal = 0;
        int answer = 0;
        for (int i = 0; i < 1000; i++) {
            if (count[i] < maxVal) {  // 0이거나 그보다 작으면 스킵
                continue;
            } else if (count[i] > maxVal) {  // 최빈값인 경우 값 교체
                maxVal = count[i];
                answer = i;
            } else if (count[i] == maxVal) {  // 기존 최빈값과 동일한 경우 최빈값 없음
                answer = -1;
            }
        }
 
        return answer;
    }
}