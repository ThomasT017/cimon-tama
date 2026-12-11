import java.util.Scanner;


public class main {
    public static void main(String[] args) 
    {
    Scanner scanner = new Scanner(System.in);

    System.out.println("Name your Cimon!");

    String name = scanner.nextLine().toUpperCase();

    Cimon cimon = new Cimon(name);
    Boss boss = new Boss("dr doofensmirtz", 100);

    System.out.println("Meet your new Cimon, " + name + "!");

    System.out.println("You trek along the earth to search for the coveted diamond encrusted anh nguyen");
    System.out.println("Suddenly, you stumble upon a cave with wild snovelberry bushes conviently placed around the perimeter of the mouth");
    System.out.println("You notice a strange, shimmering, almost blinding figure laying amongst a pile of flaming hot cheetos");
    System.out.println("Do you approach the figure? Y/N");
    String choice = scanner.nextLine();

    if(choice.equalsIgnoreCase("Y")){
        EnterCave.Start(cimon, boss, scanner);

    }
    else if (choice.equalsIgnoreCase("N")){
        System.out.println("You leave like a loser");
    }
    else {
        System.out.println("Invalid response! Choose Y or N");

    }
    if (boss.isDefeated()) {
        System.out.println("Congratuations! You defeated " + boss.getName());
    }
    else if (cimon.getHealth() <= 0) {
        System.out.println("Cimon has run out of health");
    }
    }
}

