import java.util.Random;
import java.util.Scanner;

public class DiceDuel {
    static void main() throws InterruptedException {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int playerHP = 75;
        int goblinHP = 50;

        while (playerHP > 0 && goblinHP > 0) { //while hp is more than 0

            System.out.println("");
            typePrint("Your HP: " + playerHP);
            Thread.sleep(100);
            typePrint("Goblin HP: " + goblinHP);

            Thread.sleep(400);
            System.out.println("");
            System.out.println("");
            typePrint("Press 1 to attack");
            System.out.println("");
            int choice = scanner.nextInt();
            if (choice == 1) {
                int damage = random.nextInt(6) + 5;
                goblinHP = goblinHP - damage;
                typePrint("You attacked and dealt " + damage + " damage!");
            }
        }

    }

    static void typePrint(String text) throws InterruptedException {
        for (int i = 0; i < text.length(); i++) {
            System.out.print(text.charAt(i));
            System.out.flush();
            Thread.sleep(25);
        }
        System.out.println();
        Thread.sleep(200);
    }
}
