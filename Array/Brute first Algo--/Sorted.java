//Check  of array is sorted problem

import java.util.*;
public class Sorted
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		int a[]={1,2,2,3,4};
		
		System.out.println("Display a array:");
		for(int i=0; i<a.length; i++)
		{
			System.out.printf("a[%d]------> %d\n", i,a[i]);
		}
		boolean flag=true;
		for(int i=0;i<a.length-1;i++)
		{
			if(a[i]>a[i+1])
			{
					flag=false;
					break;
			}
		}
		System.out.println(flag);
	}
}
