// 2강 복습: static, 추상 클래스
// 목표 출력
//   전사 공격력: 20
//   마법사 공격력: 30
//   만든 캐릭터 수: 2

abstract class GameCharacter {
    static int count = 0;   // 모든 캐릭터가 함께 쓰는 하나

    GameCharacter() {       // 생성자: new 할 때마다 실행된다
        // TODO 1: count를 1 올리기
        count++;
    }

    abstract int attack();  // 내용은 자식이 꼭 만든다
}

class Warrior extends GameCharacter {
    @Override
    int attack() {
        return 20;
    }
}

// TODO 2: Warrior를 보고 Mage 클래스 만들기 (공격력 30)
class Mage extends GameCharacter {
    @Override
    int attack() {return 30;}
}


public class Step6Character {
    public static void main(String[] args) {
        GameCharacter warrior = new Warrior();
        System.out.println("전사 공격력: " + warrior.attack());

        // TODO 3: Mage를 다 만들면 아래 두 줄의 // 지우기
         GameCharacter mage = new Mage();
         System.out.println("마법사 공격력: " + mage.attack());

        System.out.println("만든 캐릭터 수: " + GameCharacter.count);
    }
}
