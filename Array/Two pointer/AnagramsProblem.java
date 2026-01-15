// Q.10 Check if Two Strings Are Anagrams (Using Sorting and Two Pointers)
//Check if two strings are anagrams using sorting and comparing via two pointers.

import java.util.*;
public class AnagramsProblem
{
	public static void main(String [] x)
	{
		String s1="listen";
		String s2="silent";
		
		char[]a=s1.toCharArray();
		char[]b=s2.toCharArray();
		
		Arrays.sort(a);
		Arrays.sort(b);
		
		boolean flag=true;
		if(a.length!=b.length)
		{
			flag=false;
		}
		else
		{
			for(int i=0,j=0; i<a.length && j<b.length; i++, j++)
			{
				if(a[i]!=b[j])
				{
					flag=false;
					break;
				}
			}
		}
		
		if(flag)
		{
			System.out.println("The string are anagrams");
		}
		else
		{
			System.out.println("the String are not anagrams");
		}
	}
}
		