



import java.util.Random;
import java.util.Scanner;

public class TaskFour {
    public static void main(String[] args) {
       
        Random random = new Random();
        Scanner input = new Scanner(System.in);
        int randomNumber = random.nextInt(20) + 1;
        
        System.out.print("Enter a number between 1 to 20: ");
        int guess = input.nextInt();
        
        while(guess != randomNumber) {
          
            if (guess > randomNumber) {
                System.out.println("Too high! Try again.");
            } else if (guess < randomNumber) {
                System.out.println("Too low! Try again.");
            }
            
            System.out.print("Enter a number between 1 to 20: ");
            guess = input.nextInt();
        }
        
        System.out.println("Correct! The number was " + randomNumber);
        
    }
}
