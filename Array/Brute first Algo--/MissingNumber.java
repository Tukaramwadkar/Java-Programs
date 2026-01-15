// find Missing Number  in 1 to N Problem

import java.util.*;
public class MissingNumber
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		int a[]={1,2,3,5};
		int N=5;
		 
		int missing=0;
		 
		System.out.println("Display array");
		for(int i=0; i<a.length; i++)
		{
			System.out.printf("a[%d]------> %d\n", i, a[i]);
		}
		
		for(int i=1; i<=N; i++)
		{
			boolean found=false;
			
			for(int j=0; j<a.length; j++)
			{
				if(a[j]==i)
				{
					found=true;
					break;
				}
				
			}
			if(!found)
			{
				missing=i;
				break;
				
			}
		}
		System.out.println("Missing value are:" +missing);		
	}
}