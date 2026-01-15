

import java.util.*;
public class ProductPrice
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		double price;
		int quantity;
		double totalbill;
		double finalbill;
		
		do{
			System.out.println("====productoperation======");
			System.out.println("1. Enter product price and quantity, calculate total bill");
			System.out.println("2. Apply discount(10% if bill > 1000rs");
			System.out.println("3. Calculate GST on bill amount (18%)");
			System.out.println("4. Compare final bill amount with a given value");
			System.out.println("5. Exit program");
			
			
			System.out.println("Enter your choice");
			int choice=sc.nextInt();
			
			switch(choice)
			{
				case 1: System.out.println("Enter product price and quantity");
						System.out.println("Enter price of product ");
						price=sc.nextDouble();
						System.out.println("Enter quantity of product");
						quantity=sc.nextInt();
						totalbill=price*quantity;
						finalbill=totalbill;
						System.out.println("total bill:" +totalbill);
						break;
				
				case 2:
						if(totalbill>1000)
						{
							double discount=totalbill*(10/100);
							finalbill=totalbill-discount;
							System.out.println("Discount apply:" +discount);
							System.out.println("after discount finalbill:" +finalbill);
						}
						else
						{
							System.out.println("No discount apply:" +totalbill);
						}
						break;
			}
				
				
		}
		while(true);
		
	}
}