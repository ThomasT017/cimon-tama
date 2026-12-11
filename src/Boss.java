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
// ----------------------GETTER METHODS-----------------------
    public int getHp() {
        return hp;
    }

    public boolean getDodged() {
        return dodged;
    }
    public String getName() {
        return name;
    }
// ----------------------EFFECT METHODS-----------------------
    public void takeDamage(int amount) {
        if (amount < 0) {
            return;
        }
        hp = Math.max(0, hp - amount);
        System.out.println("\n" + name + " takes " + amount + " damage! HP: " + hp + "/" + maxHp);
    }
// ----------------------ACTION METHODS-----------------------
    public void attack(Cimon cimon) {
        System.out.println(name + " goes to attack");
        GameUtils.pause(1000);

        Random random = new Random();

        int damage = random.nextInt(11);

       if(cimon.getDodged() == false) {
            if(damage == 0) {
                System.out.println("\n" + name + " Missed!");
            }
            else {
                System.out.println(name + " Attacks " + cimon.getName() + " for " + damage + " damage!");
                cimon.takeDamage(damage);
            }
         
       }
       else {
        System.out.println(cimon.getName() + " dodged the attack!");
       }
    }

    public boolean isDefeated() {
        return hp <= 0;
    }

    public void BossTurn(Cimon cimon) {
        System.out.println("\n" + name + " is about to make its move");

        Random random = new Random();

        int choice = random.nextInt(1, 3);

        if(choice == 1){
            GameUtils.pause(1000);
            System.out.println(name + " is attacking!");
            dodged = false;
            attack(cimon);
        }
        else if(choice == 2){
            GameUtils.pause(1000);
            System.out.println("\n" + name + " is dodging");
            dodged = true;
        }
    }
} 
    

