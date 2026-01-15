//6. Count Number of Even and Odd Elements Problem: 

import java.util.*;
public class CountEvenOdd
{
	public static void main(String [] x )
	{
		Scanner sc=new Scanner(System.in);
		int a[]=new int[6];
		
		System.out.println("Enter value of array");
		for(int i=0; i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		
		int evenCount=0;
		int oddCount=0;
		for(int i=0; i<a.length; i++)
		{
			if(a[i]%2==0)
			{
				evenCount++;
			}
			else
			{
				oddCount++;
			}
		}
		System.out.println("Even count are " +evenCount+ " Odd count are " +oddCount);	
	}
}