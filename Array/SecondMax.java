//Second max in Array

import java.util.*;
public class SecondMax
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		int a[]=new int [5];
		System.out.println("Enter values in array");
		for(int i=0; i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
		int smax=Integer.MIN_VALUE;
		int max=a[0];
		for(int i=0; i<a.length; i++)
		{
			if(a[i]>max)
			{
				smax=max;
				max=a[i];
			}
			else if(a[i]>smax && a[i]!=max)
			{
				smax=a[i];
			}
			else{
			}
		}
		if(smax!=Integer.MIN_VALUE)
		{
			System.out.println("second max value is " +smax);
		}
		else{
			System.out.println("there is no second max value");
		}
	}
}
			
		
			
			
