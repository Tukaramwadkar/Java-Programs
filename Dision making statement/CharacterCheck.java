//Q10. Write a java program to input any character and check whether 
//it is alphabet, digit or special character. 

import java.util.*;
public class CharacterCheck
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter character here");
		char ch=sc.next().charAt(0);
		
		if(Character.isLetter(ch))
		{
		System.out.println("It is an Alphabet");
		}
		else if(Character.isDigit(ch))
		{
		System.out.println("It is a Digit");
		}
		else
		{
		System.out.println("It is a special character");
		}
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac CharacterCheck.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java CharacterCheck
Enter character here
4
It is a Digit

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java CharacterCheck
Enter character here
g
It is an Alphabet