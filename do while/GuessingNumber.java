/*Number Guessing Game**

**Description:**

* System generates a random number between 1–100.
* Use a do-while loop to let the user guess the number.
* If guess is too high or low, give a hint and **continue**.
* If the guess is correct, print "You guessed it!" and **break**.
*/

import java.util.*;
public class GuessingNumber
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		Random rand=new Random();
		
		int number =50;
		int guess;
		
		do
		{
		
			System.out.println("Enter random number between(1-100)");
			guess=sc.nextInt();
			
			if(guess<number)
			{
				System.out.println("(Hint) => Entered number is less than exact number");
				continue;
			}
			if(guess>number)
			{
				System.out.println("(Hint) => Entered number is greater than exact number(Try again)");
				continue;
			}
			else
			{
				System.out.println("You are guessed it!");
				break;
			}
		}
		while(true);
	}
}
		