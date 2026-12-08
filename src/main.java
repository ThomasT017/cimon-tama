import java.util.Scanner;


public class main {
    public static void main(String[] args) 
    {
    Scanner scanner = new Scanner(System.in);

    System.out.println("Name your Cimon!");

    String name = scanner.nextLine();

    Cimon cimon = new Cimon(name);
    Boss boss = new Boss("Vorgaloth", 100);

    System.out.println("Meet your new Cimon, " + name + "!");

    System.out.println("You trek along the earth to search for the coveted diamond encrusted anh nguyen");
    System.out.println("Suddenly, you stumble upon a cave with wild snovelberry bushes conviently placed around the perimeter of the mouth");
    System.out.println("You notice a strange, shimmering, almost blinding figure laying amongst a pile of flaming hot cheetos");
    System.out.println("Do you approach the figure? Y/N");
     String choice = scanner.nextLine();

    if(choice.equalsIgnoreCase("Y")){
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
            
        }
        else if(input.equals("2")){
            cimon.heal();
            
        }
        if(input.equals("3")){
            cimon.dodge();
            
        }
        if(input.equals("4")){
            cimon.train();
            
        }
        if(input.equals("5")){
            System.out.println(cimon.stats());
            
        }
        if(input.equals("6")){
            exit = true;
            System.out.println("You leave the cave like a loser");
        }
    
            

    }

    }
    if(choice.equalsIgnoreCase("N")){
        System.out.println("You leave like a loser");
    }
    if(boss.isDefeated()) {
        System.out.println("Congratuations! You defeated Vorgaloth!");
    }
    }
}

