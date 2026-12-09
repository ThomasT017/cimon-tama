public class Boss {
    private String name;
    private int hp;
    private int maxHp;

    public Boss(String name, int maxHp) {
        this.name = name;
        this.maxHp = maxHp;
        this.hp = maxHp;
    }

    public void takeDamage(int amount) {
        if (amount < 0) {
            return;
        }
        hp = Math.max(0, hp - amount);
        System.out.println(name + " takes " + amount + " damage! HP: " + hp + "/" + maxHp);
    }

    public int getHp() {
        return hp;
    }

    public boolean isDefeated() {
        return hp <= 0;
    }
    public void BossTurn() {
        System.out.println("The Boss is about to make its move");
    }
} 
    

