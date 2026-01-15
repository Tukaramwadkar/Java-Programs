import java.util.*;
public class SwapNumber
{
	public static void main(String[] x)
	{
		Scanner scanner=new Scanner (System.in);
		System.out.println("Enter first value:");
		int a=scanner.nextInt();
		
		System.out.println("Enter second value:");
		int b=scanner.nextInt();
		
		System.out.println("Before swapping: a = " + a + ", b = " + b);
		
		a=a+b;
		b=a-b;
		a=a-b;

		System.out.println("After swapping: a = " + a + ", b = " + b);
	
	}
}