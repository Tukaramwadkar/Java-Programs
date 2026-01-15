// WAP to find maximum and minimum number in array

import java.util.*;
public class FindMinMax
{
	static int a[];
	public static void main(String [] args)
	{
		a=new int [5];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter values in array");
		for(int i=0; i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
		
		System.out.println("Display array");
		for(int i=0; i<a.length; i++)
		{
			System.out.printf("a[%d]-------> %d\n", i, a[i]);
		}
		
		int min= a[0];
		int max=a[0];
		for(int i=1; i<a.length; i++)
		{
			if(a[i]<min)
			{
				min=a[i];
				
			}
			if(a[i]>max)
			{
				max=a[i];
			}
			
		}
		System.out.println("minimum number in array " +min);
		System.out.println("maximum number between array is " +max);
		
	}
}