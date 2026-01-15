//WAP to check character is alphabet or not
import java.util.*;
public class CheckAlph
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter character here");
		char ch=sc.next().charAt(0);
		
		if(ch>=65 && ch<=90 || ch>97 && ch<=122)
		{
		System.out.println("character is Alphabets");
		}
		else
		{
		System.out.println("Character is not Alphabets");
		}
	}
}
		
//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac CheckAlph.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java CheckAlph
Enter character here
g
character is Alphabets

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java CheckAlph
Enter character here
4
Character is not Alphabets