import java.util.Scanner;

public class EnterCave {
    public static void Start(Cimon cimon, Boss boss, Scanner scanner) {
        System.out.println("One step into the gaping mouth of the cave and, BOOM! You crash through a thin bore to the bottom of the pit");
        System.out.println("You wipe the suffocating dust from your eyes, from the rocks appears Vorgaloth, the Dread-Maw");
        System.out.println("What is your first move?");
        boolean exit = false;

        while (!exit && !boss.isDefeated()) {
        GameUtils.pause(2000);
        System.out.println("\n" + "Boss Health: " + boss.getHp());
        System.out.println("(1) Attack!");
        System.out.println("(2) Heal");
        System.out.println("(3) Dodge");
        System.out.println("(4) Train");
        System.out.println("(5) Check stats");
        System.out.println("(6) Quit");
        System.out.println("Enter your choice (1-6)");

        String input = scanner.nextLine().toLowerCase().trim();

        if(input.equals("1")){
            cimon.attack(boss);
            boss.BossTurn();
            
        }
        else if(input.equals("2")){
            cimon.heal();
            
        }
        else if(input.equals("3")){
            cimon.dodge();
            
        }
        else if(input.equals("4")){
            cimon.train();
            
        }
        else if(input.equals("5")){
            System.out.println(cimon.stats());
            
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
