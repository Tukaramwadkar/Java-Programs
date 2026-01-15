/* 10. Simple Calculator using Functions 
● Write separate functions: 
○ add(int a, int b) 
○ subtract(int a, int b) 
○ multiply(int a, int b) 
○ divide(int a, int b) 
● Call them based on user choice.
*/

import java.util.*;
public class CalculatorFun
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Simple Calculator");
		System.out.println("1. Add");
		System.out.println("2. Subtract");
		System.out.println("3. Multiply");
		System.out.println("4. Divide");
		
		System.out.println("Enter your choice(1-4)");
		int choice=sc.nextInt();
		
		System.out.println("Enter First Number");
		int num1=sc.nextInt();
		
		System.out.println("Enter Second Number");
		int num2=sc.nextInt();
		
		int result=0;
		switch(choice)
		{
			case 1:
				result=add(num1,num2);
				break;
			case 2:
				result=subtract(num1,num2);
				break;
			case 3:
				result=multiply(num1,num2);
				break;
			case 4:
				result=divide(num1,num2);
				break;
			default:
				System.out.println("Invalid choice!");
				return;
		}
		System.out.println("Result="  +result);
	}
	public static int add(int a, int b)
	{
		return a+b;
	}
	public static int subtract(int a, int b)
	{
		return a-b;
	}
	public static int multiply(int a, int b)
	{
		return a*b;
	}
	public static int divide(int a, int b)
	{
		if(b==0)
		{
			System.out.println("Error: Division by zero not allowed.");
			return 0;
		}
		return a/b;
	}
}