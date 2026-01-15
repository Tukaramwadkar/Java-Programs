import java.util.*;
public class Alphabets
{
	public static void main(String [] x)
	{
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter character here here");
		char ch=scanner.next().charAt(0);
		
		String result=Character.isLetter(ch)? (ch+ "is Alphabets."):(ch+ " is not an Alphabets");
		
		System.out.println("character" +result);
	}
}