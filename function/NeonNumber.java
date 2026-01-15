// 20. Write a function to check whether the given number is a neon number (sum of digits 
 // of square = number).
 
 
 import java.util.*;
public class NeonNumber
{
	
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		int num=sc.nextInt();
		isNeon(num);
	}
	static void isNeon(int num)
	{		
		int sum=0;
		int square=num*num;
		while(square>0)
		{
			int digit=square%10;
			sum=sum+digit;
			square=square/10;
		}
		if(sum==num)
			System.out.println("number is neon");
		else
			System.out.println("number is not neon");
	}
}