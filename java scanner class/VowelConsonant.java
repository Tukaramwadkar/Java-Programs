import java.util.*;
public class VowelConsonant
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter an Alphabets");
		char ch=sc.next().toLowerCase().charAt(0);
		
		String result=(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u')? ch+ " is a Vowel": ch+ "is a Consonant";
		
		System.out.println(result);
	}
}
		
//output
C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>javac VowelConsonant.java

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java VowelConsonant
Enter an Alphabets
E
e is a Vowel

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java VowelConsonant
Enter an Alphabets
Tush
tis a Consonant