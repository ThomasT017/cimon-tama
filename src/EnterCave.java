import java.util.Scanner;

public class EnterCave {
    public static void Start(Cimon cimon, Boss boss, Scanner scanner) {
        System.out.println("One step into the gaping mouth of the cave and, BOOM! You crash through a thin bore to the bottom of the pit");
        System.out.println("You wipe the suffocating dust from your eyes, from the rocks appears " + boss.getName() + ", the Dread-Maw");
        System.out.println("What is your first move?");
        boolean exit = false;

        while (!exit && !boss.isDefeated() && cimon.getHealth() > 0) {
        GameUtils.pause(2000);
        System.out.println("\n" + "Boss Health: " + boss.getHp() + "                            " + cimon.getName() + "'s STATS");
        System.out.println("(1) Attack!                                Health = " + cimon.getHealth() + " / " + cimon.getMaxHealth());
        System.out.println("(2) Heal                                   Base Attack DMG = " + cimon.getDamage());
        System.out.println("(3) Dodge                                  Energy = " + cimon.getEnergy());
        System.out.println("(4) Train                                  HP Potions = " + cimon.getNumPotions());
        System.out.println("(5) Rest");
        System.out.println("(6) Quit");
        System.out.println("Enter your choice (1-5)");

        String input = scanner.nextLine().toLowerCase().trim();

        if(input.equals("1")){
            System.out.println("You chose to attack!");
            GameUtils.pause(1000);
            boss.BossTurn();
            GameUtils.pause(1000);
            cimon.attack(boss);
            GameUtils.pause(1000);
            boss.attack(cimon);
        }
        else if(input.equals("2")){
            cimon.heal();
            GameUtils.pause(1000);
            boss.attack(cimon);
        }
        else if(input.equals("3")){
            cimon.dodge();
            GameUtils.pause(1000);
            boss.attack(cimon);
            cimon.resetDodged();
        }
        else if(input.equals("4")){
            cimon.train();
            GameUtils.pause(1000);
            boss.attack(cimon);
        }
        else if(input.equals("5")){
            cimon.rest();
            GameUtils.pause(1000);
            boss.attack(cimon);
        }
        else if(input.equals("6")){
            exit = true;
            System.out.println("You leave the cave like a loser");
        }
        else {
            System.out.println("Invalid response! Choose a number from 1-6");
        }
        
    
            

    }

    }
}
