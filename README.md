# JavaStudy

C#/Unity를 쓰던 사람이 자바와 스프링을 공부하며 남기는 기록입니다.
C#과 다른 점을 중심으로, 단계마다 작은 코드를 직접 써 보고 있습니다.

## 진행 상황

### 자바 기초

- [x] 1. 문자열 비교: [Step1Compare](src/Step1Compare.java)
- [x] 2. getter / setter: [Monster](src/Monster.java), [Step2Monster](src/Step2Monster.java)
- [x] 3. 상속과 인터페이스: [Slime](src/Slime.java), [Attackable](src/Attackable.java)
- [x] 4. 컬렉션(개수 세기): [Step4Count](src/Step4Count.java)
- [x] 5. 람다와 스트림: [Step5Stream](src/Step5Stream.java)
- [x] 6. 예외
- [ ] 7. 어노테이션

### 복습과 연습

- [x] static과 추상 클래스: [Step6Character](src/Step6Character.java)
- [x] 별 찍기(Scanner, 이중 반복문): [StarTest](src/StarTest.java)
- [ ] 킹슬라임 턴제 전투(enum, 캡슐화, 특성 부품으로 리팩토링 중): [battle](src/battle)

### 스프링 기본

- [ ] 시작 전

## C#과 달랐던 점

| C# | 자바 |
|---|---|
| 문자열을 `==`로 비교 | `equals`로 비교 |
| `Main`은 보통 하나 | 클래스마다 `main`을 둘 수 있음 |
| 인터페이스 이름에 `I`를 붙임 | 보통 붙이지 않음 |
| `Dictionary`에서 없는 키를 꺼내면 예외 | `Map.get`은 `null`을 돌려줌 |
| 키 타입이 다르면 컴파일 오류 | `Map.get`, `getOrDefault`는 아무 타입이나 받음 |

## 실행 환경

- JDK 25
- IntelliJ IDEA
