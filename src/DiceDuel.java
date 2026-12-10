import java.util.Random;
import java.util.Scanner;

public class DiceDuel {
    static void main() throws InterruptedException {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int playerHP = 75;
        int goblinHP = 50;

        while (playerHP > 0 && goblinHP > 0) { //while hp is more than 0

            clearScreen();

            System.out.println();
            typePrint("Your HP: " + playerHP);
            Thread.sleep(100);
            typePrint("Goblin HP: " + goblinHP);

            Thread.sleep(400);
            System.out.println();
            System.out.println();
            typePrint("1 to attack");
            System.out.println();

            int choice = scanner.nextInt();
            System.out.println();

            if (choice == 1) {
                int roll = random.nextInt(100); //rolls 0 to 99

                if (roll < 65) { //65% chance to hit
                    int damage = random.nextInt(14) + 1;
                    goblinHP = goblinHP - damage;
                    typePrint("You attack and... ");
                    Thread.sleep(1000);
                    typePrint("dealt " + damage + " damage!");
                    System.out.println();
                }

                else if (roll < 85) { //20% chance to miss
                    typePrint("You attack and... "); //missed attack
                    Thread.sleep(1000);
                    typePrint("missed!");
                    System.out.println();
                }

                else {
                    int damage = random.nextInt(14) + 1; //15% chance to miss and goblin counter
                    playerHP = playerHP - damage;
                    typePrint("You throw yourself at the Goblin and miss...");
                    Thread.sleep(750);
                    typePrint("and the goblin lunges at you! You took " + damage + " damage!");
                    System.out.println();
                }
                    Thread.sleep(1500);
            }

            if (goblinHP > 0 && playerHP > 0) {
                int goblinRoll = random.nextInt(100);//rolls 0 to 99

                if (goblinRoll < 70) {//70% chance for the goblin to attack
                    int goblinDamage = random.nextInt(9) + 1;
                    playerHP = playerHP - goblinDamage;
                    typePrint("The goblin charges at you, you took " + goblinDamage + " damage!");
                    Thread.sleep(1000);
                    System.out.println();
                }

                else {//30% chance the goblin misses
                    typePrint("The goblin lunges at you...");
                    Thread.sleep(1000);
                    typePrint("and it misses!");
                    System.out.println();
                }

            }

        }

        if (playerHP > 0) {
            typePrint("Victory!");
            typePrint("You slay the Goblin.");
        }

        else {
            typePrint("You fall to your knees, the goblin raising its dagger once more.");
            Thread.sleep(1000);
            typePrint("You have been defeated.");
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

    static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

 }
