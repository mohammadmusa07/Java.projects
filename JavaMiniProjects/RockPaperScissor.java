import java.util.Scanner;
import java.util.Random;

public class RockPaperScissor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        System.out.println("**************************************");
        System.out.println("WELCOME TO ROCK PAPER SCISSOR GAME!");
        System.out.println("**************************************");
        char wantsToPlayAgain;
        int won = 0;
        int lost = 0;
        int tied = 0;
        do {
            String[] moves = { "1. ROCK", "2. PAPER", "3. SCISSOR" };
            System.out.println("WHAT WOULD YOU LIKE TO CHOOSE ? ");
            for (int i = 0; i < moves.length; i++) {
                System.out.println(moves[i] + " ");
            }
            int input = sc.nextInt();
            if (input > 0 && input < 4) {
                String playerInput = moves[input - 1];

                String computerInput = moves[random.nextInt(moves.length)]; // REMEMBER HOW THIS IS DONE
                System.out.println("COMPUTER USES \n" + computerInput);
                System.out.println();
                if (playerInput == computerInput) {
                    System.out.println("TIE");
                    tied++;
                } else if ((playerInput == moves[0] && computerInput == moves[2]) ||
                        (playerInput == moves[1] && computerInput == moves[0]) ||
                        (playerInput == moves[2] && computerInput == moves[1])) {
                    System.out.println("YOU WIN");
                    won++;
                } else {
                    System.out.println("COMPUTER WINS");
                    lost++;
                }

            } else {
                System.out.println("INVALID INPUT");
            }
            System.out.println("DO YOU WANT TO PLAY AGAIN ? (Y/N) ");
            wantsToPlayAgain = sc.next().toUpperCase().charAt(0);
            if (wantsToPlayAgain != 'Y' && wantsToPlayAgain != 'N') {
                System.out.println("INVALID INPUT");
            }

        } while (wantsToPlayAgain == 'Y');
        System.out.print("YOU WON " + won + " TIMES ");
        System.out.print(", LOST " + lost + " TIMES ");
        System.out.println("AND THE MATCH TIED " + tied + " TIMES");
        System.out.println();
        System.out.println("THANKYOU FOR PLAYING");
        sc.close();
    }
}
