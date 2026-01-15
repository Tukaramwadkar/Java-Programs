//Q61. Write a menu-driven program in java using switch case. 
 //           1.Addition 
 //           2.Subtraction 
 //           3.Multiplication 
  //          4,Division 



import java.util.*;
public class MenudrivenProgram
{
	public static void main(String [] x)
	{
		Scanner sc= new Scanner(System.in);
		int choice;
		double num1, num2, result;
		
		System.out.println("=====Simple calculator menu=====");
		System.out.println("1. Addition");
		System.out.println("2. Subtraction");
		System.out.println("3. Multiplication");
		System.out.println("4. Division");
		System.out.println(" Enter your choice (1-4):");
		choice=sc.nextInt();
		
		System.out.println("Enter first number:");
		num1=sc.nextDouble();
		System.out.println("Enter second number");
		num2=sc.nextDouble();
		
		switch(choice)
		{
		case 1:
			result=num1+num2;
			System.out.println("Result:" +result);
			break;
		case 2:
			result=num1-num2;
			System.out.println("Result:" +result);
			break;
		case 3:
			result=num1*num2;
			System.out.println("Result:" +result);
			break;
		case 4:
			if(num2 !=0)
			{
			result=num1/num2;
			System.out.println("Result:" +result);
			}
			else
			{
			System.out.println("Error:Cannot divide by zero");
			}
			break;
		default:
		System.out.println("Invalid choice");
		}
	}
}
		
		
		