//WAP using recursion prints table

import java.util.*;
public class RecursionFun
{	
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number ");
		int num= sc.nextInt();
		show(num,0);
	}
	public static void show(int x, int count)
	{
		++count;
		if(count>10)
		{
			System.out.println("End");
		}
		else
		{
			System.out.printf("%d\n", count*x);
			show( x,count);
		}
	}
}