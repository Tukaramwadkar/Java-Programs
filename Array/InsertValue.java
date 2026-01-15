//WAP to insert value at specific index of array

import java.util.*;
public class InsertValue
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter size of array");
		int size=sc.nextInt();
		
		int arr1[]=new int[size];
		
		System.out.println("Enter element from array");
		for(int i=0; i<size;i++)
		{
			arr1[i]=sc.nextInt();
		}
		
		System.out.println("Display array");
		for(int i=0; i<size; i++)
		{
			System.out.printf("[%d]------> %d\n", i, arr1[i]);
		}
		
		System.out.println("Enter index to insert:");
		int index=sc.nextInt();
		
		System.out.println("Enetr value to insert");
		int value=sc.nextInt();
		
		int newarr[]=new int [arr1.length+1];
		
		
		for(int i=0, j=0; i<newarr.length;i++)
		{
			if(i==index)
			{
				newarr[i]=value;
			}
			else
			{
				newarr[i]=arr1[j];
				j++;
			}
		}
		
		
		System.out.println("Array after insertion:");
		for(int i=0;i<newarr.length;i++)
		{
			System.out.print(newarr[i]+ " ");
		}
		
	}
}		