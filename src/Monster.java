// 2번: getter/setter 연습. 아래 세 가지를 직접 채워 보세요.
public class Monster {
    // TODO 1. 밖에서 직접 못 바꾸는 int 필드 hp
    private int cap_Hp;

    // TODO 2. hp를 돌려주는 getHp()
    public int getHp() {
        return cap_Hp;
    }

    // TODO 3. hp를 바꾸는 setHp(int hp). 0보다 작으면 0으로 저장
    public void  setHp(int hp) {
        if (hp <= 0) {
            cap_Hp = 0;

        } 
        else {
            cap_Hp = hp;
        }

    }
}
