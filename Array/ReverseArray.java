//WAP to Display the reverse array

import java.util.*;
public class ReverseArray
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		int a[]=new int[5];
		
		System.out.println("Enter element in array");
		for(int i=0; i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
		
		System.out.println("display the array");
		for(int i=0; i<a.length; i++)
		{
			System.out.printf("a[%d]----> %d\n",i, a[i]);
		}
		System.out.println("display the reverse array");
		for(int i=(a.length-1);i>=0;i--)
		{
			System.out.printf("a[%d]----> %d\n",i, a[i]);
		}
	}
}