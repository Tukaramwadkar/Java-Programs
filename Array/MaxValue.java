//max value in array


import java.util.*;
public class MaxValue
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		int a[]=new int[5];
		System.out.println("Enter values of array");
		for(int i=0; i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
		int max=a[0];
		for(int i=1; i<a.length; i++)
		{
			if(a[i]>max)
			{
				max=a[i];
			}
		}
		System.out.println("Max value is "+max);
	}
}