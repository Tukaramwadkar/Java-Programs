//using do while loop
/* Atm pin validation
    - Ask user for 4 digit Atm pin
	-give max 3 attempts to enter correct pin
	-if the pin is correct print " Access Granted and "break" the loop.
	-if attempts are over, print " card Blocked"
*/
import java.util.*;
public class AtmPinValid
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		int originalpin=2000;
		int count=1;
		
		
		do
		{
			System.out.println("Enter your four Digit Pin");
			int userpin=sc.nextInt();
			count++;
			if(originalpin==userpin)
			{
				System.out.println("Access Granted");
			}
			else
			{
				System.out.println("please Enter correct pin");
				break;
			}
		}
		while(count>=4)
			if(count>=3)
			{
				System.out.println("your attempts are over card is block");
			}
	}
}
				
			
		
		