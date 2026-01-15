/*Password Strength Checker**

**Description:**

* Ask the user to enter a password in a do-while loop.
* If the password length is less than 6 characters, display a message and **continue** to re-ask.
* If the password is "quit", stop asking (**break**).
* Otherwise, print "Password accepted" and exit.
*/

import java.util.*;
public class passwordStrenghtChecker
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		
		do
		{
			System.out.println("Enter password");
			String pwd=sc.nextLine();
			
			if(pwd.length()<6)
			{
				System.out.println("password short and less than 6, Try Again!");
				continue;
			}
			if(pwd.equals("quit"))
			{
				break;
			}
			
			System.out.println("Password Accepted");
			break;
		}
		while(true);
	}
}