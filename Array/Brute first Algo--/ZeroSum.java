//2. Check for Triplets with Zero Sum Problem: 

import java.util.*;
public  class ZeroSum
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		
		int a[]={-1,0,1,2,-1,-4};
		
		boolean flag=false;
		
		for(int i=0; i<a.length-2; i++)
		{
			for(int j=i+1; j<a.length-1; j++)
			{
				for(int k=j+1; k<a.length; k++)
				{
					if(a[i]+ a[j]+a[k]==0)
					{
						System.out.println("(" +a[i]+ ", " +a[j]+ ", " +a[k] + ")");
						flag=true;
						break;
					}
					
				}
			}
		}
		if(!flag)
		{
			System.out.println("No triplets found");
		}
	}
}
		