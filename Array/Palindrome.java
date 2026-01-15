//WAP to check array are palindrome or not

import java.util.*;
public class Palindrome
{
	public static void main(String [] x)
	{
		int a[]=new int [5];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enetr value of array");
		for(int i=0; i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
		
		System.out.println("Display array");
		for(int i=0;i<a.length; i++)
		{
			System.out.printf("a[%d]----> %d\n",i,a[i]);
		}
		
		int b[]=new int[a.length];
		for(int i=0;i<a.length;i++)
		{	
			b[i]=a[a.length-1-i];
		}
		
		boolean flag=true;
		for(int i=0;i<a.length; i++)
		{
			if(a[i]!=b[i])
			{
				flag=false;
				break;
			}
		}
		if(flag)
		{
			System.out.println("array iss  palindrome");
		}
		else
		{
			System.out.println("array is not palindrome");
		}
	}
}