/*
E-commerce Checkout Simulation**

**Description:**

* Display a list of items with prices.
* Use a do-while loop to let the user keep adding items to the cart until they type "checkout".
* If they type "skip", use **continue** to skip adding that item.
* On checkout, print the total and exit the loop.
*/

import java.util.*;
public class CheckoutSim
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		String choice;
		int TotalBill=0;
		
		do
		{
			System.out.println("-----List of item-----");
			System.out.println("1. fruits => 200 rs");
			System.out.println("2. clothes => 500 rs");
			System.out.println("3. shooes => 300 rs");
			System.out.println("4. watch => 400 rs");
			System.out.println("checkout for exit");
			
			
			System.out.println("Enter choice");
			choice=sc.next();
			
			choice=choice.toLowerCase();
			
			switch(choice)
			{
				case "1": TotalBill+=200;
				break;
				case "2": TotalBill+=500;
				break;
				case "3": TotalBill+=300;
				break;
				case "4": TotalBill+=400;
				break;
			
				case "checkout": System.out.println("Total Bill=" +TotalBill);
				break;
				
				case "skip": break;
				default:
					System.out.println("Wrong Choice !");
			}
		}
		while(!choice.equalsIgnoreCase("checkout"));
	}
}
		
			

