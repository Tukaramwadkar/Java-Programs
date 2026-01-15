//WAP to create two array size 5  and check array is anagram or not.

import java.util.*;
public class Anagram
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		
		int a[] =new int [5];
		int b[]=new int [5];
		
		
		System.out.println("Ente value in first array");
		for(int i=0; i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
		
		System.out.println("Enter values in second array");
		for(int i=0; i<b.length; i++)
		{
			b[i]=sc.nextInt();
		}
		
		Arrays.sort(a);
		Arrays.sort(b);
		boolean flag= true;
		
		for(int i=0; i<a.length; i++)
		{
			if(a[i]!=b[i])
			{
				flag=false;
				break;
			}
		}
		if(flag)
		{
			System.out.println("Array is anagram");
		}
		else
		{
			System.out.println("Array is not anagram");
		}
	}
}

