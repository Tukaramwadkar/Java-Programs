import java.util.*;
public class ModScannerApp
{
	public static void main (String []x )
	{
		Scanner xyz=new Scanner(System.in);
		int a,b,c;
		System.out.println("Enter first value");
		a=xyz.nextInt();
		System.out.println("Enter Second value");
		b=xyz.nextInt();
		c=a%b;
		
		System.out.println("Value of c is" +c);
	}
}