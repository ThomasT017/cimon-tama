public class Cimon 
{
    private String name;
    private int energy;
    private int health;
    private int sanity;
    private int damage;
    private int MaxHealth;


    public Cimon(String name) 
    {
        this.name = name;
        MaxHealth = 50;
        health = 50;
        energy = 100;
        sanity = 100;
        damage = 10;
    }


    public int getDamage() 
    {
        return damage;
       
    }
    public int getSanity() 
    {
        return sanity;
       
    }
    public int getHealth()
    {
        return health;
    }
    public int getEnergy()
    {
        return energy;
    }
    public String stats() {
        return name + "'s STATS" + "\n" +
                "Health = " + health + "\n" +
                "Attack DMG = " + damage + "\n" +
                "Sanity = " + sanity + "\n" +
                "Energy = " + energy + "\n";
       
    }
    public void takeDamage(int amount)
    {
        health -= amount;
        if (health < 0)
        {
            health = 0;
        }
    }
    public void spendEnergy(int amount)
    {
        energy -= amount;
    }

    // Action methods
    public void attack(Boss boss) 
    {
        System.out.println(name + " is attacking!");
        boss.takeDamage(damage);

    }
    public void heal() 
    {
       System.out.println(name + " Got away and drank a health potion");
       health += 10;
       if(health > MaxHealth){
        health = MaxHealth;
       }

    }
    public void dodge() 
    {
        System.out.println(name + " is dodging!");
        spendEnergy(10);
    }
    public void train() 
    {
        damage += 5;
        sanity -= 5;
    }
       
    
}
    








