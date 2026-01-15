/*
8. Find Square of a Number 
● Create a class SquareFinder with a method square that calculates 
the square of a number. 
● Explanation: Covers single-parameter logic in methods.
*/

class SquareFinder
{
	void square(int num)
	{
		int square=num*num;
		System.out.println("Square of number is " +square);
	}
}
public class Q8
{
	public static void main(String [] x)
	{
		SquareFinder s1=new SquareFinder();
		int num;
		s1.square(12);
	}
}