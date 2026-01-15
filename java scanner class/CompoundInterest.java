import java.util.*;
public class CompoundInterest
{
	public static void main(String[] x)
	{
		Scanner scanner=new Scanner (System.in);
		System.out.println("Enter initial principle balance:");
		double P=scanner.nextDouble();
		
		System.out.println("Enter annual interest rate:");
		double r=scanner.nextDouble();
		
		
		System.out.println("Enter number of times applied per time period:");
		double n=scanner.nextDouble();
		
		System.out.println("Enter number of time periods elapsed");
		double t=scanner.nextDouble();
		
		double A=P*Math.pow((1+r/n),n*t);
		
		System.out.println("Simple interest are" +A);
	}
}
		