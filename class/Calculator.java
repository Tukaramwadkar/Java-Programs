/*
2. Implement a Calculator 
● Create a class Calculator with methods add, subtract, multiply, and 
divide for two numbers. Call them from the main method and print 
results. 
● Explanation: Teaches basic arithmetic operations using methods.

*/

class cal         //class declare
{
	int a;
	int b;
	void showvalue(int x, int y)//methods
	{
		a=x;
		b=y;
	}
	void add()
	{
		System.out.println("addition are "  +(a+b));
	}
	void sub()
	{
		System.out.println("subtraction are " +(a-b));
	}
	void mul()
	{
		System.out.println("multiplication are " +(a*b));
	}
	void div()
	{
		System.out.println("dividation are " +(a/b));
	}
}
public class Calculator
{
	public static void main(String [] x)
	{
		cal c1=new cal();//object create
		
		c1.showvalue(4,2);//object declaration
		c1.add();
		c1.sub();
		c1.mul();
		c1.div();
	}
}
		
		
		
		
		
		
		
		
		
		