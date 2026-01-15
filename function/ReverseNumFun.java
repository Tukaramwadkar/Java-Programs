//3. Write a function to find the reverse of a number. 

public class ReverseNumFun
{
	/*
	public static void main(String [] x)
	{
		int num=2345;
		isReverse(num);
	}
	static void isReverse(int num)
	{
		int rev=0;
		while(num!=0)
		{
			int digit=num%10;
			rev=rev*10+digit;
			num=num/10;
		}
		System.out.print(rev);
	}
}
*/

	public static void main(String [] x)
	{
		int num=2345;
		int res=isReverse(num);
		System.out.println("Reverse num is "+res);
	}
	static int isReverse(int num)
	{
		int rev=0;
		while(num!=0)
		{
			int digit=num%10;
			rev=rev*10+digit;
			num=num/10;
		}
		return rev;
	}
}