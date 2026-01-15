//10. Write a program to count the number of digits in a given number using recursion.

public class Q10
{
	public static void main (String [] x)
	{
		int num=1345670;
		int count=0;
		counDigit(num,count);
	}
	static void counDigit(int num, int count)
	{
		if(num==0)
		{
			System.out.println("digit count is " +count+ " ");
			return;
		}
		counDigit( num/10, count+1);
	}
}