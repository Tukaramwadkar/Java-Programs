//write a java program to calculate sum of array is size 5.

import java.util.*;
public class SumArray
{
	static int a[];
	public static void main(String [] x)
	{
		a=new int[5];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter values of array");
		
		for(int i=0; i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
		
		System.out.println("Display values of Array");
		for(int i=0; i<a.length;i++)
		{
			System.out.printf("a[%d]----> %d\n" ,i,a[i]);
		}
		
		int sum=0;
		for(int i=0; i<a.length;i++)
		{
			sum=sum+a[i];
		}
		System.out.println("Sum of array are:" +sum);
	}
}