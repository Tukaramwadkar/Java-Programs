//WAP to check the given char is vowel or consonant
import java.util.*;
public class VowelConsonant
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter char here");
		char ch=sc.next().charAt(0);
		
		if (ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u')
		{
		System.out.println("character is vowel");
		}
		else
		{
		System.out.println("character is consonant");
		}
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac VowelConsonant.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java VowelConsonant
Enter char here
e
character is vowel

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java VowelConsonant
Enter char here
d
character is consonant