/*
3. Compare Two Numbers 
● Create a class NumberComparison with a method compare that 
checks if two numbers are equal, greater, or less. 
● Explanation: Introduces conditional statements in a method. 
*/



class campare
{
	int a;
	int b;
	void showvalue(int x, int y )
	{
		a=x;
		b=y;
	}
	void check()
	{
		if(a==b)
		{
			System.out.println("both numbers are equal");
		}	
		else if(a>b )
		{
			System.out.println("numbers " +a+ " is greater than " +b);
		}
		else
		{
			System.out.println("numbers " +a+ " is less than " +b);
		}
	}
}
public class NumberComparison
{
	public static void main(String [] x)
	{
		campare c1=new campare();
		int a,b;
		c1.showvalue(5,8);
		c1.check();
	}
}
		