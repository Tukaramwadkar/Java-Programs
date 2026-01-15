//find pronic number

import java.util.*;
public class PronicNumber
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the value of n: ");
		int n =sc.nextInt();
		
		System.out.println("pronic numbers between 1 and " +n+ "are:");
		
		for (int i=1; i<=n; i++)
		{
			boolean flag=false;
			for(int X=0; X<=i; X++)
			{
				if(X*(X+1)==i)
				{
					flag=true;
					break;
				}
			}
			if(flag)
			{
				System.out.print(i+ " ");
			}
		}
	}
}
