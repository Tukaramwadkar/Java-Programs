//WAP to delelte the value of specific index

import java.util.*;
public class DeleteValue
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		
		int arr[]={1,2,3,4,5};
		
		System.out.println("Display the array");
		for(int i=0; i<arr.length; i++)
		{
			System.out.printf("a[%d]-----> %d\n" ,i,arr[i]);
		}
		
		System.out.println("Enter index to array for delete");
		int index=sc.nextInt();
		
		int newarr[] = new int [arr.length-1];
		
		for(int i=0, j=0; i<arr.length; i++)
		{
			if(i==index)
			{
				continue;
			}
			else{
				newarr[j]=arr[i];
				j++;
			}
		}
		
		System.out.println("Array after deletion:");
		for(int i=0;i<newarr.length; i++)
		{
			System.out.println(newarr[i]+ " ");
		}
		
	
	}
}