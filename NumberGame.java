
import java.util.Scanner;

public class NumberGame {
    static int level=1;
    static int score=0;
    
    public static void guessTheNumber(Scanner sc)
    {
        int num = 1 + (int)( Math.random()*(level*10) );
        int chances = 5;
        System.out.println("\nLevel "+level);

        System.out.println("A number is chosen between 1 and "+(level*10)+".");
        System.out.println("You have " + chances + " attempts to guess the correct number.");
        for (int i = 0; i < chances; i++) {
            System.out.print("Enter your guess: ");
            int guess = sc.nextInt();
            if (guess == num) {
                System.out.println(" Congratulations! You guessed the correct number.");
                level++;
                score+=10;
                System.out.println("Score : "+ score);
                return;
            }
            else if (guess < num) {
                System.out.println(" The number is greater than " + guess);
            }
            else {
                System.out.println( " The number is less than " + guess);
            }
        }
        System.out.println("Game Over!");
        System.out.println("\nThe correct number was "+num);
        System.out.println("Your Score : "+ score);
    }

    public static void main(String[] args)
    {
      Scanner sc=new Scanner(System.in);
       while (true) {
            guessTheNumber(sc);
            System.out.print("\nDo you want to play next level? (yes/no): ");
            String choice = sc.next().toLowerCase();

            if (!choice.equals("yes")) {
                System.out.println("\nThank you for playing!");
                break;
            }
        }
    }
}