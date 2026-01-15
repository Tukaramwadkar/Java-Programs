//Q24. Write a java program to check whether a character is uppercase or lowercase alphabet. 

import java.util.*;
public class UppercaseLowercase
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

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac UppercaseLowercase.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java UppercaseLowercase
Enter characterhere
e
characteris Lowercase

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java UppercaseLowercase
Enter characterhere
S
Character is uppercase

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java UppercaseLowercase
Enter characterhere
3
Not an Alphabets
