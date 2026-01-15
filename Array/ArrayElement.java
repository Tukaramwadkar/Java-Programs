

import java.util.*;
public class ArrayElement
{
	static int a [];
	public static void main(String [] x)
	{
		a=new int[5];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter values in array");
		
		for(int i=0; i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("Display element from array");
		for(int i=0; i<a.length; i++)
		{
			System.out.printf("a[%d] ------> %d\n",i, a[i]);
		}
	}
}

	