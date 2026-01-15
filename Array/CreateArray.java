//write a java program to take input form array of size 5 and display it.

import java.util.*;
public class CreateArray 
{
	static int a[];
	public static void main (String [] x)
	{
		a=new int[5];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value of Array");
		
		for(int i=0; i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
		
		System.out.println("Display array");
		for(int i=0; i<a.length; i++)
		{
			System.out.printf("a[%d]-------> %d\n", i,a[i]);
		}
	}
}