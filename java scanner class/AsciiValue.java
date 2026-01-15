import java.util.*;
public class AsciiValue
{
	public static void main(String[] x)
	{
		Scanner scanner=new Scanner (System.in);
		
		System.out.println("Enter a character:");
		char ch=scanner.next().charAt(0);
		
		int ascii=(int) ch;
		System.out.println("The Ascii value of given character " +ascii);
	}
}