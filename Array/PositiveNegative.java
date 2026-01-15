//WAP to find positive and negative number in array


import java.util.*;
public class PositiveNegative 
{
	static int a[];
	public static void main (String [] x)
	{
		a=new int[5];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value of array");
		
		for(int i=0; i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
		
		System.out.println("Display Array");
		for(int i=0; i<a.length; i++)
		{
			System.out.printf("a[%d] -------> %d\n", i,a[i]);
		}
		
		for(int i=0;i<a.length; i++)
		{
			if(a[i]>0)
			{
				System.out.println(a[i]+ " is positive number");
			}
			else
			{
				System.out.println(a[i]+ " is Negative number");
			}
		}
		
	}
}
