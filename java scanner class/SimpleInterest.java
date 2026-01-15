import java.util.*;
public class SimpleInterest
{
	public static void main(String[] x)
	{
		Scanner scanner=new Scanner (System.in);
		System.out.println("Enter initial principle balance:");
		double P=scanner.nextDouble();
		
		System.out.println("Enter annual interest rate:");
		double r=scanner.nextDouble();
		
		System.out.println("Enter Time (in year):");
		double t=scanner.nextDouble();
		
		double A=P*(1+r*t);
		
		System.out.println("Simple interest are" +A);
	}
}
		