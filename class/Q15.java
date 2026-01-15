/* 15. Swap Two Numbers 
● Create a class Swapper with a method swap that swaps the values of 
two numbers without using a third variable. 
● Explanation: Covers mathematical operations for swapping.
*/

class Swapper 
{
	void swap(int a, int b)
	{
		System.out.println("Before swapping: a=" +a+ " b=" +b);
		
		a=a+b;
		b=a-b;
		a=a-b;
		
		System.out.println("After swapping: a=" +a+ " b=" +b);
	}
}
public class Q15
{
	public static void main(String [] x)
	{
		Swapper s1=new Swapper();
		s1.swap(10,20);
	}
}
		