//11. Write a program to reverse a given number using recursion.

public class Q11
{
	public static void main(String [] x)
	{
		int num=1879;
		int rev=0;
		reverseNum(num,rev);
	}
	static void reverseNum(int num,int rev)
	{
		if(num==0)
		{
			System.out.println(rev+ " ");
			return;
			
		}
		reverseNum(num/10,rev*10+(num%10));
	}
}