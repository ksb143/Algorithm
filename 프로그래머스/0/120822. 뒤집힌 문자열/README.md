# [level 0] 뒤집힌 문자열 - 120822 

[문제 링크](https://school.programmers.co.kr/learn/courses/30/lessons/120822) 

## 💭 풀이 기록

**상태:** ✅ 혼자 해결

**느낀 점:** StringBuffer 같은 메서드 기억이 희미해서 그걸 다시 복기하면서 풀었다 한 번 정리해볼 필요가 있다.

### String 관련

#### String

Java의 String은 한 번 생성하면 문자열 내용을 변경할 수 없는 불변객체

#### StringBuffer vs StringBuilder

`StringBuffer`은 Java에서 문자열을 수정할 수 있는 가변 문자열 클래스로 문자열을 반복해서 추가하거나 수정할 때 활용하는 클래스로 주요 메서드에 동기화가 적용되어 여러 스레드가 동시에 같은 객체에 접근할 때 동시 실행을 제어
`StringBuilder`는 StringBuffer과 동일한 역할을 하지만 StringBuffer와 다르게 주요 메서드에 동기화가 적용되지 않아서 알고리즘 문제 같이 하나의 스레드에서 문자열을 다룰 때 적합 

- `append("abc")` 문자열 끝에 추가
- `insert(1, "x")` 지정한 인덱스에 삽입
- `delete(1, 3)` 인덱스 1부터 3 직전까지 삭제
- `reverse()` 문자열 뒤집기
- `length()` 현재 문자열 길이 반환
- `toString()` String 객체로 변


### 성능 요약

메모리: 82.7 MB, 시간: 0.18 ms, 언어: Java

### 구분

코딩테스트 연습 > 코딩테스트 입문

### 채점결과

정확성: 100.0<br/>합계: 100.0 / 100.0

### 제출 일자

2026년 12월 07일 21:29:29

> 출처: 프로그래머스 코딩 테스트 연습, https://school.programmers.co.kr/learn/challenges
