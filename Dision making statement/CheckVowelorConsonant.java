// character is vowel or consonant

import java.util.*;
public class CheckVowelorConsonant
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter character here");
		char ch=sc.next().charAt(0);
		
		ch=Character.toLowerCase(ch);
		
		if((ch>='a' && ch<='z'))
		{
			if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u')
			{
				System.out.println(ch+ "is vowels");
			}
			else
			{
				System.out.println(ch+ "is consonant");
			}
		}
		else{
			System.out.println("Invalid input! not alphabets");
		}
	}
}