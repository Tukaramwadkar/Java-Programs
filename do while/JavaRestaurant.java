/* Restaurant Ordering System**

**Description:**

* Show menu items and let user order.
* If they choose "skip", **continue** to next iteration without adding to order.
* If "done" is entered, **break** and print final bill.
* Implement using a do-while loop.
*/

import java.util.*;
public class JavaRestaurant
{
	public static void main(String[] x)
	{
		Scanner sc=new Scanner(System.in);
		String choice;
		double totalbill=0;
		
		System.out.println("============Menu Item==========");
		System.out.println(" 1. Pizza => 200rs");
		System.out.println(" 2. Burger => 100rs");
		System.out.println(" 3. Pasta => 200rs");
			
		System.out.println("type 'skip' to skip order & 'done' to finish");
		
		do
		{
			System.out.println("Enter your choice here");
			choice=sc.next();
			
			if(choice.equals("skip"))
			{
				System.out.println("skip the order");
				continue;
			}
			
			if(choice.equals("done"))
			{
				break;
			}
			
			switch(choice)
			{
				case "1": 
					totalbill+=200;
					System.out.println("pizza added!");
					break;
					
				case "2": 
					totalbill+=100;
					System.out.println("Burger added!");
					break;
				
				case "3": 
					totalbill+=200;
					System.out.println("pasta added!");
					break;
			
				default:
					System.out.println("Invalid choice please try again!");
					
			}
		}
		while(true);
			System.out.println ("===========TotalBill=============");
			System.out.println("Total amount" +totalbill);
	}
}
			 