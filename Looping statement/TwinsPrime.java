//print Automorphic number

import java.util.*;
public class AutomorphicApp
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value of n:");
		int n=sc.nextInt();
		
		int i=1;
		System.out.println("Automorphic number between 1 and " +n+ "are");
		
		while(i<=n0
		{
			int square=i*i;
			int num=i;
			boolean flag=true;
			
			while(num>0)
			{
				if(num %10!=square%10)
				{
					flag=false;
					break;
				}
				num=num/10;
				square=square/10;
			}
			if(isAuto)
			{
				System.put.println(i);
				
			}
			i++;
		}
	}
}