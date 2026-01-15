//Q32. Display 1 to nth Duck number

import java.util.*;
public class DuckApp
{	
	public static void  main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=sc.nextInt();
		
		for(int i=1; i<=n;i++)
		{
			int num=i;
			boolean flag=false;
			while(num>0)
			{
				int rem=num%10;
				if(rem==0)
				{
					flag=true;
					break;
				}
			num=num/10;
			}
			if(flag)
			{
				System.out.println(i);
			}
		}
	}
}
			