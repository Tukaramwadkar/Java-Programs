/*
Email Address Validator**

**Description:**

* Ask the user for an email address.
* If email doesn’t contain '@', **continue** to ask again.
* If user enters "cancel", **break**.
* Use a do-while loop to validate and accept only proper emails.

*/

import java.util.*;
public class EmailValidation
{
	public static void main (String [] x)
	{
		Scanner sc=new Scanner(System.in);
		String email;
		
		do
		{
			System.out.println("Enter your Email Address (type 'cancel' for exit)");
			email=sc.next();
			
			if(email.equalsIgnoreCase("cancel"))
			{
				System.out.println("Process cancel");
				break;
			}
			
			if(email.contains("@"))
			{
				System.out.println("valid email");
				continue;
			}
			else{
				System.out.println("Invalid Email");
				break;
			}
		}
		while(true);
	}
}
