import java.util.*;

public class ludo
{
    public static int snakes()
    {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        String col1 = "", col2 = "", col3 = "";
        String pl1 = "", pl2 = "", pl3 = "";
        String colour;
        
        int p1 = 0, p2 = 0, p3 = 0;  // positions
        int players;

        System.out.println("WELCOME TO SNAKES AND LADDER :)");
        System.out.println("How many players are going to play (2 or 3): ");
        players = sc.nextInt();

        // ---------------- PLAYER INPUT ----------------
        if (players == 2)
        {
            sc.nextLine();
            System.out.println("Enter Player 1 name: ");
            pl1 = sc.nextLine();
            System.out.println("Enter Player 2 name: ");
            pl2 = sc.nextLine();

            System.out.println("Choose colour for Player 1 (Blue/Red): ");
            col1 = sc.nextLine();

            if (col1.equals("Blue"))
                col2 = "Red";
            else if (col1.equals("Red"))
                col2 = "Blue";
            else
            {
                System.out.println("Invalid colour!! Setting default colours.");
                col1 = "Blue";
                col2 = "Red";
            }
            System.out.println(pl1 + " is " + col1);
            System.out.println(pl2 + " is " + col2);
        }
        else if (players == 3)
        {
            sc.nextLine();
            System.out.println("Enter Player 1 name: ");
            pl1 = sc.nextLine();
            System.out.println("Enter Player 2 name: ");
            pl2 = sc.nextLine();
            System.out.println("Enter Player 3 name: ");
            pl3 = sc.nextLine();

            System.out.println("Choose colour for Player 1 (Blue/Red/Yellow): ");
            col1 = sc.nextLine();

            System.out.println("Choose colour for Player 2: ");
            col2 = sc.nextLine();
            
            if (col1.equals("Blue") && col2.equals("Red"))
                col3 = "Yellow";
            else if (col1.equals("Red") && col2.equals("Yellow"))
                col3 = "Blue";
            else if (col1.equals("Yellow") && col2.equals("Blue"))
                col3 = "Red";
            else
                col3 = "Green";  // fallback
            
            System.out.println(pl1 + " is " + col1);
            System.out.println(pl2 + " is " + col2);
            System.out.println(pl3 + " is " + col3);
        }

        // ---------------- GAME LOGIC ----------------
        System.out.println("\nGAME STARTS NOW!");
        System.out.println("Reach 100 to WIN.\n");

        boolean win = false;

        while (!win)
        {
            // ---------------- PLAYER 1 TURN ----------------
            System.out.println(pl1 + " press Enter to roll dice...");
            sc.nextLine();
            int dice = rand.nextInt(6) + 1;
            System.out.println(pl1 + " rolled: " + dice);
            p1 += dice;

            p1 = checkSnakeLadder(p1);
            System.out.println(pl1 + " is now at: " + p1);

            if (p1 >= 100)
            { 
                System.out.println("\n🎉 WINNER: " + pl1);
                break; 
            }

            // ---------------- PLAYER 2 TURN ----------------
            System.out.println(pl2 + " press Enter to roll dice...");
            sc.nextLine();
            dice = rand.nextInt(6) + 1;
            System.out.println(pl2 + " rolled: " + dice);
            p2 += dice;

            p2 = checkSnakeLadder(p2);
            System.out.println(pl2 + " is now at: " + p2);

            if (p2 >= 100)
            { 
                System.out.println("\n🎉 WINNER: " + pl2);
                break; 
            }

            // ---------------- PLAYER 3 TURN ----------------
            if (players == 3)
            {
                System.out.println(pl3 + " press Enter to roll dice...");
                sc.nextLine();
                dice = rand.nextInt(6) + 1;
                System.out.println(pl3 + " rolled: " + dice);
                p3 += dice;

                p3 = checkSnakeLadder(p3);
                System.out.println(pl3 + " is now at: " + p3);

                if (p3 >= 100)
                { 
                    System.out.println("\n🎉 WINNER: " + pl3);
                    break; 
                }
            }
        }

        return 0;
    }

    // ----------- SNAKES & LADDERS POSITIONS ------------
    public static int checkSnakeLadder(int pos)
    {
        switch(pos)
        {
            // Ladders
            case 4: return 14;
            case 9: return 31;
            case 20: return 38;
            case 28: return 84;

            // Snakes
            case 17: return 7;
            case 54: return 34;
            case 62: return 19;
            case 98: return 79;
        }
        return pos;
    }

    // ---------------- MAIN ----------------
    public static void main(String[] args)
    {
        snakes();
    }
}
