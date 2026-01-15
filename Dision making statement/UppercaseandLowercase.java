//Q24. Write a java program to check whether a character is uppercase or lowercase alphabet. 

import java.util.*;
public class UppercaseandLowercase
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter characterhere");
		char ch=sc.next().charAt(0);
		
		if(ch>='A'  && ch<='Z')
		{
		System.out.println("Character is uppercase");
		}
		else if(ch>='a'  && ch<='z')
		{
		System.out.println("character is Lowercase");
		}
		else
		{
		System.out.println("Not an Alphabets");
		}
	}
}
