//Given an array [] an integer determine whether there exists a pair of elements (i,j) in 
//any match with target elements  .


import java.util.*;
public class MatchTarget
{

	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		int a[]=new int [5];
		System.out.println("Enter values in array");
		for(int i=0;i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
		
		System.out.println("Enter target elements:");
		int target=sc.nextInt();
		
		System.out.println("Display array values");
		for(int i=0; i<a.length; i++)
		{
			System.out.printf("a[%d]----> %d\n", i, a[i]);
		}
		
		
		boolean flag=false;
		for(int i=0;i<a.length;i++)
		{
			for(int j=(i+1); j<a.length; j++)
			{
				if((a[i] +a[j])==target)
				{
					flag=true;
					System.out.printf("(%d,%d)" ,i,j);
					break;
				}
			}
		}
		if(flag)
		{
			System.out.println("pair found");
		}
		else{
			System.out.println("There is no pair of target element");
		}
	}
}