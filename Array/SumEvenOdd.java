//WAP to calculate the sum of even or odd numbers.

/*public class SumEvenOdd
{
	public static void main(String [] x)
	{
		int a[]={20,4,5,8,7};
		
		int evensum=0, oddsum=0;
		for(int i=0; i<a.length; i++)
		{
			if(a[i]%2==0)
			{
				evensum+=a[i];
			}
			else
			{
				oddsum+=a[i];
			}
		}
		System.out.println("Sum of Even number is:" +evensum);
		System.out.println("Sum of Odd number is:" +oddsum);
	}
}
*/
//-----------------------------------------------------------------------

import java.util.*;
public class SumEvenOdd
{
	static int a[];
	public static void main(String [] x)
	{
		a=new int[5];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter element in array");
		for(int i=0;i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("Display element");
		for(int i=0; i<a.length;i++)
		{
			System.out.printf("a[%d]----> %d\n", i,a[i]);
		}
		
		int evensum=0, oddsum=0;
		for(int i=0; i<a.length; i++)
		{
			if(a[i]%2==0)
			{
				evensum+=a[i];
			}
			else
			{
				oddsum+=a[i];
			}
		}
		System.out.println("Sum of Even number is:" +evensum);
		System.out.println("Sum of Odd number is:" +oddsum);
	}
}