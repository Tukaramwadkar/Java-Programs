// 19. Write a function to find the product of digits of a given number.

import java.util.*;
public class ProductDigit
{
	
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		int num=sc.nextInt();
		productDigit(num);
	}
	static void productDigit(int num)
	{
		int product=1;
		while(num!=0)
		{
			int digit=num%10;
			product=product*digit;
			num=num/10;
		}
		System.out.println("product of digit is "+product);
	}
}