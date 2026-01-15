import java.util.*;
public class DigitLetterCharacter
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any character:");
		char ch=sc.next().charAt(0);
		
		String result=Character.isLetter(ch)? (ch+ "is an Alphabets."):
					  Character.isDigit(ch)?  (ch+ "is an Digit."):
					  (ch+ " is a Special Character");
					  
		System.out.println(result);
	}
}

//output C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>javac DigitLetterCharacter.java

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java DigitLetterCharacter
Enter any character:
r
ris an Alphabets.

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java DigitLetterCharacter
Enter any character:
4
4is an Digit.

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java DigitLetterCharacter
Enter any character:
@
@ is a Special Character