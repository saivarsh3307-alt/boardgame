import java.util.*;

// ----------------------------------------
// PLAYER CLASS
// ----------------------------------------
class Player {
    private String name;
    private String color;
    private int position;

    public Player(String name, String color) {
        this.name = name;
        this.color = color;
        this.position = 0;  // Start position
    }

    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }
}


// ----------------------------------------
// BOARD CLASS (Snakes & Ladders)
// ----------------------------------------
class Board {

    // checks if player hit snake or ladder
    public int checkPosition(int pos) {

        switch (pos) {
            // ------ LADDERS ------
            case 4: return 14;
            case 9: return 31;
            case 20: return 38;
            case 28: return 84;

            // ------ SNAKES ------
            case 17: return 7;
            case 54: return 34;
            case 62: return 19;
            case 98: return 79;
        }
        return pos;
    }
}


// ----------------------------------------
// GAME CLASS
// ----------------------------------------
class Game {
    private Player[] players;
    private Board board;
    private Random rand;
    private Scanner sc;

    public Game() {
        sc = new Scanner(System.in);
        rand = new Random();
        board = new Board();
    }

    // Setup players and assign colors
    public void setupPlayers() {

        System.out.println("How many players (2 or 3)? ");
        int count = sc.nextInt();
        sc.nextLine();

        players = new Player[count];

        String[] colors2 = {"Blue", "Red"};
        String[] colors3 = {"Blue", "Red", "Yellow"};

        for (int i = 0; i < count; i++) {
            System.out.println("Enter Player " + (i + 1) + " Name: ");
            String name = sc.nextLine();

            String color = (count == 2) ? colors2[i] : colors3[i];

            players[i] = new Player(name, color);

            System.out.println(name + " is assigned the color: " + color);
        }
    }

    // Main loop of the game
    public void startGame() {
        System.out.println("\n🎮 GAME STARTED 🚀 ");
        System.out.println("First to reach 100 WINS!\n");

        boolean won = false;

        while (!won) {

            // Each player takes turn
            for (Player p : players) {

                System.out.println(p.getName() + " press ENTER to roll dice...");
                sc.nextLine();

                int dice = rand.nextInt(6) + 1;
                System.out.println("🎲 " + p.getName() + " rolled: " + dice);

                int newPos = p.getPosition() + dice;

                // Check snakes and ladders
                newPos = board.checkPosition(newPos);

                p.setPosition(newPos);

                System.out.println("➡ " + p.getName() + " moved to: " + newPos);

                // Win condition
                if (newPos >= 100) {
                    System.out.println("\n🏆 WINNER: " + p.getName() + " 🏆");
                    won = true;
                    break;
                }
            }
        }
    }
}


// ----------------------------------------
// MAIN CLASS
// ----------------------------------------
public class LudoOOPsimple {
    public static void main(String[] args) {

        Game game = new Game();

        game.setupPlayers();
        game.startGame();
    }
}
