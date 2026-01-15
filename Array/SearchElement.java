//WAP to search element in array , its element found or not.

import java.util.*;
public class SearchElement
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		int a[]={10,4,56,14,3};
		
		System.out.println("Enter element you want to search");
		int ele=sc.nextInt();
		
		boolean flag=false;
		
		for(int i=0;i<a.length; i++)
		{
			if(a[i]==ele)
			{
				flag=true;
				break;
			}
			
		}
		if(flag)
		{
			System.out.println("Element " +ele+ " found in array");
		}
		else
		{
			System.out.println("Element " +ele+ " not found in array");
		}
	}
}
		