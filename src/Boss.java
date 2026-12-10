import java.util.Random;

public class Boss {
    private String name;
    private int hp;
    private int maxHp;
    private boolean dodged;

    public Boss(String name, int maxHp) {
        this.name = name;
        this.maxHp = maxHp;
        this.hp = maxHp;
        this.dodged = false;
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
    public boolean getDodged() {
        return dodged;
    }
    public void attack(Cimon cimon) {

        Random random = new Random();

        int damage = random.nextInt(11);

        System.out.println(name + "Attacks" + cimon.getName() + "for" + damage + "damage!");

        cimon.takeDamage(damage);
    }

    public boolean isDefeated() {
        return hp <= 0;
    }
    public void BossTurn() {
        System.out.println("\n" + "The Boss is about to make its move");

        Random random = new Random();

        int choice = random.nextInt(5);

        if(choice == 1){
            System.out.println("The Boss is attacking!");
        }
        else if(choice == 2){
            System.out.println("The Boss is dodging");
            dodged = true;
        }
    }
} 
    

