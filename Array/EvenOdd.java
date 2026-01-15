// find Even odd number in array

import java.util.*;
public class EvenOdd
{	
	static int a[];
	public static void main(String [] x)
	{
		a=new int[5];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter values in array");
		for(int i=0; i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
		
		System.out.println("Display the Array");
		for(int i=0; i<a.length; i++)
		{
			System.out.printf("a[%d]-------> %d\n", i,a[i]);
		}
		
		
		for(int i=0; i<a.length; i++)
		{
			if(a[i] %2==0)
			{
				System.out.println(a[i]+" is even number");
			}
			else
			{
				System.out.println(a[i]+ " is odd number");
			}
		}
	}
}
		
	