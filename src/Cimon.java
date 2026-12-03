public class Cimon {
    private String name;
    private int energy;
    private int health;
    private int sanity;
    private int damage;


    public Cimon(String name) {
        this.name = name;
        this.energy = 100;
        this.health = 50;
        this.sanity = 100;
        this.damage = 10;
    }


    public int attack() {
        System.out.println(name + " is attacking!");
    }
    public void heal() {
       System.out.println(name + " is taking a nap");
       health += 10;
       if(health > 50){
        health = 50;
       }

    }
    public void dodge() {
        System.out.println(name + " is dodging!");
    }
    public int train() {
        System.out.println(name + " is training!");
        damage += 5;
        sanity -= 5;
        return damage;
    
       
    }
    public int getDamage() {
        System.out.println(name + " is training!");
        return damage;
       
    }
    public int getSanity() {
        System.out.println(name + " is training!");
        return sanity;
       
    }
    public String getName()
    {
        return name;
    }
    public int getHealth()
    {
        return health;
    }
       
    }
    public String stats() {
        return name + "'s STATS" +
                "Health = " + health + "\n" +
                "Attack DMG = " + damage + "\n" +
                "Sanity = " + sanity;
       
    }






