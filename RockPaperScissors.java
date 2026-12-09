import java.util.Scanner;
import java.util.Random;
/**
 * Class description.
 *
 * @author Devyn Geering <dageerin@mtu.edu>
 * @author Colin Amend <cjamend@mtu.edu>
 * @date 11/11/2026
 */
public class RockPaperScissors {

    /**
     * Plays rounds of Rock, Paper, Scissors against the computer until a win or loss occurs.
     *
     * @return true if the user wins, false if the user loses.
     */
    public boolean rockPaperScissors() {
        String[] input = {"rock", "paper", "scissors"};
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        while (true) {
            System.out.println("Enter rock, paper, or scissors: ");
            String userChoice = scanner.nextLine().trim().toLowerCase();
            
            int randomIndex = random.nextInt(3);
            String computerChoice = input[randomIndex];
            System.out.println("Computer chose: " + computerChoice);
            
            if (userChoice.equals(computerChoice)) {
                System.out.println("It's a tie! Play again.");
            } else if ((userChoice.equals("rock") && computerChoice.equals("scissors")) ||
                    (userChoice.equals("paper") && computerChoice.equals("rock")) ||
                    (userChoice.equals("scissors") && computerChoice.equals("paper"))) {
                return true;
            } else {
                return false;
            }
        }
    }

    /**
     * Runs the Rock, Paper, Scissors game and prints the final outcome.
     *
     * @param args command-line arguments (not used).
     */

    public static void main(String[] args) {
        RockPaperScissors runner = new RockPaperScissors();
        if (runner.rockPaperScissors()) {
            System.out.println("You win!");
        }
        else {
            System.out.println("You lost.");
        }
    }
}
