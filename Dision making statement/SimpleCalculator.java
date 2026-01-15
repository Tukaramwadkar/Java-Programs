//Q52: Create a Java program to simulate a simple calculator using a switch case. 
//It should take two numbers and an operator (+, -, *, /, %) as input and perform the
 //corresponding operation. 
//Explanation: 
 //Use a switch on the operator to handle different arithmetic operations. 
 //Add default to handle invalid operators. 
 
 
 
import java.util.*;
public class SimpleCalculator
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number");
		double num1=sc.nextDouble();
		
		System.out.println("Enter second number");
		double num2=sc.nextDouble();

		System.out.println("Enter operators(+, -, *, %, /)");
		char operator=sc.next().charAt(0);
		
		double result;
		
		switch(operator)
		{
		case'+':
			result=num1+num2;
			System.out.println("Result:" +result);
			break;
		case'-':
			result=num1-num2;
			System.out.println("Result:" +result);
			break;
		case'*':
			result=num1*num2;
			System.out.println("Result:" +result);
			break;
		case'/':
			if(num2 !=0)
			{
			result=num1/num2;
			System.out.println("Result:"+result);
			}
			else
			{
			System.out.println("Error:cannot divided by zero");
			}
			break;
		case'%':
			if(num2 !=0)
			{
			result=num1 % num2;
			System.out.println("Result:"+result);
			}
			else
			{
			System.out.println("Error:cannot find reminder by zero");
			}
			break;
		default:
			System.out.println("Invalid operator!");
			
		}
	}
}