//Square Calculate

import java.util.*;
public class Function
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		int num=sc.nextInt();
		
		calSquare(num);
		
	}
	public static void calSquare(int num)
	{
		System.out.println("Square is " +(num*num));
	}
}