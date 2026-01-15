/*
11. Reverse a Number 
● Create a class NumberReverser with a method reverse that reverses 
a given integer number. 
● Explanation: Covers basic loops for number manipulation. 
*/


class NumberReverser
{
	void reverse(int num)
	{
		int rev=0;
		while(num>0)
		{
			int digit=num%10;
			rev=rev*10+digit;
			num=num/10;
		}
		System.out.println("reversed number is " +rev);
	}
}
public class Q11
{
	public static void main(String [] x)
	{
		NumberReverser s1=new NumberReverser();
		int num;
		s1.reverse(126783);
	}
}