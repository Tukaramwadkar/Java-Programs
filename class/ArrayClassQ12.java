/*Q12. Check Array is Palindrome or Not
Class: ArrayPalindrome
Functions:
void inputArray(int arr[])
boolean isPalindrome()
Logic: Compare arr[i] with arr[n-i-1].

*/

import java.util.*;
class ArrayPalindrome
{
	int a[];
	void inputArray(int arr[])
	{
		a=arr;
	}
	boolean isPalindrome(int a[])
	{
		int n=a.length;
		for(int i=0; i<n/2; i++)
		{
			if(a[i]!=a[n-i-1])
			{
				return false;
			}
		}
		return true;
	}
}
public class ArrayClassQ12
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		int a[]=new int [4];
		System.out.println("Enter Element in array");
		for(int i=0; i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
		
		ArrayPalindrome p1=new ArrayPalindrome();
		p1.inputArray(a);
		
		if(p1.isPalindrome(a))
		{
			System.out.println("Array is palindrome");
		}
		else
		{
			System.out.println("Array is not palindrome");
		}
	}
}