import java.util.Scanner;
import java.util.Random;
public class GuessMyNumber
{
    public static void main(String[] args) {
        final String LOW_1 = "Way too low! Guess much higher.";
        final String HIGH_1 = "Way too high! Guess much lower.";
        final String LOW_2 = "Far below the target! Try a lot higher.";
        final String HIGH_2 = "Pretty high! Go down a fair amount.";
        final String CLOSE_LOW_1 = "Practically there, but low! Guess the tiniest bit higher.";
        final String CLOSE_HIGH_1 = "Practically there, but high! Guess the tiniest bit lower.";
        final String CLOSE_LOW_2 = "So very close! Barely too low.";
        final String CLOSE_HIGH_2 = "Right there, yet above! Try a fraction lower.";
        final String CLOSE_LOW_3 = "Incredibly close! Just a whisper too low";
        final String CLOSE_HIGH_3 = "Just over! Go down a small amount.";
        boolean guessed = false;
        Scanner in = new Scanner(System.in);
        Random random = new Random();
        System.out.print("I'm thinking of a six digit number. Can you guess what it is?");
        int number = random.nextInt(899999)+100000;
        
        while(!guessed) {
        int guess = in.nextInt();
        
        if (number == guess) {
            guessed = true;
            System.out.printf("Congratulations, you guessed it! This round’s number is %d.\n",guess);
            System.out.println("The number has been reset. A new round of guessing has started. Good luck everyone!");
        }
        else if (guess<100000 || guess>999999){
            guessed = false;
            System.out.println("Please enter a six digit number");
        }
        else if (guess - number <= 5000 && guess - number > 0) {
            guessed = false;
            int prompt = random.nextInt(2)+1;
            if (prompt == 1) {
                System.out.println(CLOSE_HIGH_1);
            }
            else if (prompt == 2) {
                System.out.println(CLOSE_HIGH_2);
            }
            else if (prompt == 3) {
                System.out.println(CLOSE_HIGH_3);
            }
        }
        else if (guess - number >= -5000 && guess - number < 0) {
            guessed = false;
            int prompt = random.nextInt(2)+1;
            if (prompt == 1) {
                System.out.println(CLOSE_LOW_1);
            }
            else if (prompt == 2) {
                System.out.println(CLOSE_LOW_2);
            }
            else if (prompt == 3) {
                System.out.println(CLOSE_LOW_3);
            }
        }
        else if (guess - number < -5000){
            guessed = false;
            int prompt = random.nextInt(1)+1;
            if (prompt == 1) {
                System.out.println(LOW_1);
            }
            else if (prompt == 2) {
                System.out.println(LOW_2);
            }
        }
        else if (guess - number > 5000){
            guessed = false;
            int prompt = random.nextInt(1)+1;
            if (prompt == 1) {
                System.out.println(HIGH_1);
            }
            else if (prompt == 2) {
                System.out.println(HIGH_2);
            }
        }
        else {
            guessed = false;
        }
        }
        }
    }
    

    
