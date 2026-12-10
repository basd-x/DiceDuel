import java.util.Random;
import java.util.Scanner;

public class DiceDuel {

    static final String RESET = "\u001B[0m"; //reset colour
    static final String RED = "\u001B[38;5;196m"; //red for damage to player
    static final String PINK = "\u001B[38;5;213m"; //pink for player health
    static final String CAMO_GREEN = "\u001B[38;5;107m"; //camo for goblin health
    static final String DARK_GREEN = "\u001B[38;5;28m"; //dark green for damage to goblin
    static final String GOLD = "\u001B[38;5;220m";     // gold for victory message
    static final String DARK_RED = "\u001B[38;5;124m"; //dark red for defeat message
    static final String ORANGE = "\u001B[38;5;208m"; //orange for miss

    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int playerHP = 75;
        int goblinHP = 50;

        typePrint("Enter your name: ");
        clearInput();
        String playerName = scanner.nextLine();

        while (playerHP > 0 && goblinHP > 0) { //while hp is more than 0

            clearScreen();

            System.out.println();
            typePrint(PINK + playerName + RESET + "'s HP: " + PINK + playerHP + RESET);
            Thread.sleep(100);
            typePrint(CAMO_GREEN + "Goblin" + RESET + "'s HP: " + CAMO_GREEN + goblinHP + RESET);

            Thread.sleep(400);
            System.out.println();
            System.out.println();
            typePrint("1 to attack");
            System.out.println();

            clearInput();
            int choice = scanner.nextInt();
            System.out.println();

            if (choice == 1) {
                int roll = random.nextInt(100); //rolls 0 to 99

                if (roll < 65) { //65% chance to hit
                    int damage = random.nextInt(14) + 1;
                    goblinHP = goblinHP - damage;
                    typePrint("You attack and... ");
                    Thread.sleep(1000);
                    typePrint("dealt " + DARK_GREEN + damage + " damage!" + RESET);
                    System.out.println();
                }

                else if (roll < 85) { //20% chance to miss
                    typePrint("You attack and... "); //missed attack
                    Thread.sleep(1000);
                    typePrint(ORANGE + "missed!" + RESET);
                    System.out.println();
                }

                else {
                    int damage = random.nextInt(14) + 1; //15% chance to miss and goblin counter
                    playerHP = playerHP - damage;
                    typePrint("You throw yourself at the Goblin and " + ORANGE + "miss..." + RESET);
                    Thread.sleep(750);
                    typePrint("and the goblin lunges at you! You took " + RED + damage + " damage!" + RESET);
                    System.out.println();
                }
                    Thread.sleep(1500);
            }

            if (goblinHP > 0 && playerHP > 0) {
                int goblinRoll = random.nextInt(100);//rolls 0 to 99

                if (goblinRoll < 70) {//70% chance for the goblin to attack
                    int goblinDamage = random.nextInt(9) + 1;
                    playerHP = playerHP - goblinDamage;
                    typePrint("The goblin charges at you, you took " + RED + goblinDamage + " damage!" + RESET);
                    Thread.sleep(1000);
                    System.out.println();
                }

                else {//30% chance the goblin misses
                    typePrint("The goblin lunges at you...");
                    Thread.sleep(1000);
                    typePrint("and it " + ORANGE + "misses!" + RESET);
                    System.out.println();
                }

            }
        Thread.sleep(3000); //pause before next turn
        }

        if (playerHP > 0) {
            typePrint(GOLD + "Victory!" + RESET);
            typePrint("You have slain the Goblin.");
        }

        else {
            typePrint("You fall to your knees, the goblin raising its dagger once more.");
            Thread.sleep(1000);
            typePrint(DARK_RED + "You have been defeated." + RESET);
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

    static void clearInput() throws java.io.IOException {
        while (System.in.available() > 0) {
            System.in.read();
        }
    }

 }
