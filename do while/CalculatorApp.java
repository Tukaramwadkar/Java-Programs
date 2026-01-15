//Menu Driven Calculator
/*
	- Display a menu with 4 operations: Add, Subtract, Multiply, Divide.
    - Use a do-while loop to keep showing the menu until the user chooses "Exit".
    - Use **continue** to skip calculation if the user enters an invalid choice.
    - If the user enters "Exit", **break** the loop.
*/

import java.util.*;
public class CalculatorApp
{
	public static void main(String [] x)
	{
		
		do
		{
			Scanner sc=new Scanner(System.in);
			System.out.println("------Menu-----------");
			System.out.println("1. Addition");
			System.out.println("2. Subtracct");
			System.out.println("3. Multiply");
			System.out.println("4. divide");
			System.out.println("5. Exit");
		
			System.out.println("Enter you choice");
			int ch=sc.nextInt();
			
			if(ch==5)
			{
				System.out.println("Good by");
				break;
			}
			if (ch<1 || ch>5)
			{
				System.out.println("Invalid Input");
				continue;
			}
		
			System.out.println("Enter first number");
			int a=sc.nextInt();
			System.out.println("Enter second  number");
			int b=sc.nextInt();
		
			switch(ch)
			{
				case 1: 
					int add=a+b;
					System.out.println("Addition of a & b is:" +add);
					break;
				
				case 2: 
					int sub=a-b;
					System.out.println("Subtraction of a & b is:" +sub);
					break;
				
				case 3: 
					int mul=a*b;
					System.out.println("Multiplication of a & b is:" +mul);
					break;
				
				case 4: 
					if(b==0)
					{
						System.out.println("Not division ");
					}
					else
					{
						int div=a/b;
						System.out.println("dividation of a & b is:" +div);
					}
					break;
				
			}
		}
		while(true);
		
	}
}