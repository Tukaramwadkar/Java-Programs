import java.util.*;
public class EvenOdd
{
	public static void main(String [] x)
	{
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter a number:");
		int num=scanner.nextInt();

		
		String result=(num%2==0)? " number is Even": "number is odd" ;
		
		System.out.println(num+ "is an"  +result+ ".");
	}
}