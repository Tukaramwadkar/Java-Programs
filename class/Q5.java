/*
5. Calculate Simple Interest 
● Create a class SimpleInterest with a method calculate that computes 
simple interest given principal, rate, and time. 
● Explanation: Demonstrates mathematical formula implementation.
*/

class SimpleInterest
{
	void calculate(double p, double r, double t)
	{
		System.out.println("principal:" +p);
		System.out.println("Rate of Interest" +r+ "%");
		System.out.println("Time: " +t+ "years");

		double simpleInterest=(p*r*t)/100;
		System.out.println("Simple interest is:" +simpleInterest);
	}
}
public class Q5
{
	public static void main(String [] x)
	{
		SimpleInterest c1=new SimpleInterest();
		double p,r,t;  
		c1.calculate(5000,7.5,2);
	}
}