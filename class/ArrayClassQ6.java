/*
Q6. Reverse the Array 
● Class: ArrayReverse 
● Functions: 
○ void inputArray(int arr[]) 
○ void reverseArray(int arr[])
*/

import java.util.*;
class ArrayReverse
{
	int a[];
	void inputArray(int m[])
	{
		a=m;
	}
	void reverseArray()
	{
		System.out.println("Reverse array");
		for(int i=a.length-1; i>=0; i--)
		{
			System.out.print(a[i]+ " ");
		}
		System.out.println();
	}
}
public class ArrayClassQ6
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
		ArrayReverse a1=new ArrayReverse();
		a1.inputArray(a);
		a1.reverseArray();
	}
}
	
	