//Q36. Compare two numbers: greater, smaller, or equal. 
  
//    Input: Two integers 
 //   Logic: if-else if 
 //   Output: Greater, smaller, or equal. 
          



import java.util.*;
public class CompareInteger
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number here");
		int num1=sc.nextInt();
		
		System.out.println("Enter second number here");
		int num2=sc.nextInt();
		
		if (num1>num2)
		{
		System.out.println(" first number is greater");
		}
		else if(num1<num2)
		{
		System.out.println(" first number is smaller");
		}
		else
		{
		System.out.println("Both number are equal");
		}
	}
}