// Q. 29 given two imteger, write java program to find the quotient and remainder 
//    using only arithmatic operation
//  Input: dividend=20, divisor=3
//   Output:Quotient=6,Remainder=2


public class QuotientRemainder
{
	public static void main (String [] x)
	{
		int dividend=20;
		int divisor=3;
		
		int quotient=dividend/divisor;
		int remainder=dividend%divisor;
		
		System.out.println("Quotient" +quotient);
		System.out.println("Remainder" +remainder);
		
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Bitwise operator>javac QuotientRemainder.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Bitwise operator>java QuotientRemainder
Quotient6
Remainder2