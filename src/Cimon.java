// 1. randomness in damage for boss and player
// defenseness and health 
// random outcome for tools and potions
// Graphical User Interface
// framework for ui
// unit tests - test for boundary conditions
// try catch - exemption handler

import java.util.Random;

public class Cimon 
{
    private String name;
    private int energy;
    private int health;
    private int damage;
    private int MaxHealth;
    private int MaxEnergy;
    private int NumOfPotions;
    private boolean dodged;


    public Cimon(String name) 
    {
        this.name = name;
        MaxHealth = 50;
        health = 50;
        MaxEnergy = 100;
        energy = 100;
        damage = 10;
        this.dodged = false;
        NumOfPotions = 4;
        
    }
    
    public Cimon(String name, int damage) 
    {
        this.name = name;
        MaxHealth = 25;
        health = 25;
        MaxEnergy = 50;
        energy = 50;
        damage = damage;
        this.dodged = dodged;
        NumOfPotions = 4;
        
    }

    public int getDamage() {
        return damage;
    }

    public int getNumPotions() {
        return NumOfPotions;

    }
    public int getMaxEnergy() {
        return MaxEnergy;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getEnergy() {
        return energy;
    }

    public boolean getDodged() {
        return dodged;
    }
    public int getMaxHealth() {
        return MaxHealth;
    }

    public void resetDodged() {
        dodged = false;
    }

    public String stats() {
        return name + "'s STATS" + "\n" +
                "Health = " + health + "\n" +
                "Attack DMG = " + damage + "\n" +
                "Energy = " + energy + "\n";
       
    }
    public void takeDamage(int amount) {
        health -= amount;
        if (health < 0)
        {
            health = 0;
        }
    }

    public void spendEnergy(int amount) {
        energy -= amount;
    }

// ----------------------ACTION METHODS-----------------------
    public void attack(Boss boss) 
    {
        Random random = new Random();

        int damage = random.nextInt(11);

        if(boss.getDodged() == false) {
            if(damage < 3 && damage > 0) {
            System.out.println("\n" + name + " barely grazed him and deals " + damage + " damage!");
            boss.takeDamage(damage);
            }
            else if(damage == 0) {
            System.out.println("You missed!");
            boss.takeDamage(damage);
            }
            else {
            System.out.println("\n" + name + " deals " + damage + " Damage!");
            boss.takeDamage(damage);
            } 

            }
        else {
        System.out.println("\n" + name + " attacks, but " + boss.getName() + " dodges!");
        }
    }

    public void heal() 
    {
       System.out.println(name + " Got away and drank a health potion");
       health += 10;
       if(health > MaxHealth){
        health = MaxHealth;
       }
       NumOfPotions --;

    }

    public void dodge() 
    {
        System.out.println(name + " is dodging!");
        spendEnergy(10);
        dodged = true;
    }

    public void train() 
    {
        //int energy = new random.nextInt()
        //damage += ;
    }
    public void rest() {
        System.out.println("You decide to let " + name + "rest");
        energy += 10;

        if (energy > MaxEnergy) {
            energy = MaxEnergy;
        }
    }
       
    
}
    








