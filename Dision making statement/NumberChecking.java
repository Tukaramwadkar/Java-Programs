//Q62. Write a menu-driven program in java using switch case. 
//            1.Check Number is positive , negative or zero. 
//            2.Check Number is even or odd. 
//            3.Write a c program to find the max number using 2 numbers. 
  
  
import java.util.*;
public class NumberChecking
{
	public static void main(String [] x)
	{
		Scanner sc= new Scanner(System.in);
		int choice;
		
		
		System.out.println("=====Number operation=====");
		System.out.println("1. Check if number is positive,negative or zero");
		System.out.println("2. check number is even or odd");
		System.out.println("3. find max of two number");
		System.out.println(" Enter your choice (1-3):");
		choice=sc.nextInt();

		switch(choice)
		{
			case 1:
				System.out.println("Enter number");
				int num1=sc.nextInt();
				if(num1>0)
				{
				System.out.println("Number is positive");
				}
				else if(num1<0)
				{
				System.out.println("Number is Negative");
				}
				else
				{
				System.out.println("Number is zero");
				}
				break;
			case 2:
				System.out.println("Enter number");
				int num2=sc.nextInt();
				if(num2%2==0)
				{
				System.out.println("Number is Even");
				}
				else
				{
				System.out.println("Number is odd");
				}
				break;
			case 3:
				System.out.println("Enter first number");
				int a=sc.nextInt();
				System.out.println("Enter second number");
				int b=sc.nextInt();
				int max=(a>b)?a:b;
				System.out.println("Maximum number is:"  +max);
				break;
			
			default:
				System.out.println("Invalid choice");
			
		}
	}
}