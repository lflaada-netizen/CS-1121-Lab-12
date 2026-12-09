import java.util.Scanner;
import java.util.Random;

/**
 * Class description.
 *
 * @author labmate1 <Me: lflaada@mtu.edu>
 * @author labmate2 <lamyers@mtu.edu>
 * @date 11/11/2026
 */
public class RockPaperScissors {

    /**
     * Method description.
     *
     * @return returnvalue description.
     */
    public boolean rockPaperScissors() {
    	String[] rpc = {"rock", "paper", "scissors", "rock"};
    	Scanner scanner = new Scanner(System.in);
    	Random rng = new Random();
    	while(true) {
    	System.out.printf("%s \n%s \n%s \n: ", rpc[0], rpc[1], rpc[2]);
    	
    	String input = scanner.next();
    
    	int sysChoice= rng.nextInt(3);
    	
    	System.out.println(rpc[sysChoice]);
    
    	if (!input.equals(rpc[0]) && !input.equals(rpc[1]) && !input.equals(rpc[2])) {
    	System.out.println("That's not an option, try again! \n");
    	}
    	
    	else if (input.equals(rpc[sysChoice])) { 
    	System.out.println("draw") ;
    	}
    	
    	else if(input.equals(rpc[sysChoice+1])) {
    		scanner.close();
    		return true; 
    	}
    	else {
    		scanner.close();
    		return false;
    	}
    }
 }
    /**
     * Method description.
     *
     * @param args parameter description.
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

