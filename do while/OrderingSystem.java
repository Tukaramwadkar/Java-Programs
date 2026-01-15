/*Restaurant Ordering System**

**Description:**

* Show menu items and let user order.
* If they choose "skip", **continue** to next iteration without adding to order.
* If "done" is entered, **break** and print final bill.
* Implement using a do-while loop.
*/

import java.util.Scanner;
public class OrderingSystem
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		double totalBill=0;
		String choice;
		
		System.out.println("====Menu====");
		System.out.println("1. pizza => 200");
		System.out.println("2. Burger => 120");
		System.out.println("3. pasta=> 150");
		System.out.println("type 'skip' to skip order, 'done' to finish.");
		
		do
		{
			System.out.println("Enter your choice(1-3)");
			choice=sc.next();
			
			if(choice.equals("skip"))
			{
				System.out.println("Skipping ");
				continue;
			}
			if(choice.equals("done"))
			{
				break;
			}
			
			switch(choice)
			{
				case "1":
					totalBill+=200;
					System.out.println("pizza added!");
					break;
				case "2":
					totalBill+=120;
					System.out.println("Burger added!");
					break;
				case "3":
					totalBill+=150;
					System.out.println("pista added!");
					break;
				default:
					System.out.println("Invalid choice, please try again.");
			}
		}
		while(true);
		System.out.println("====Final Bill====");
		System.out.println("Totala Amount:" +totalBill);
		
	}
}
			

	