//13. Write a program to find the product of digits of a given number using recursion. 

public class Q13
{
	public static void main(String [] x)
	{
		int num=2342;
		int product=1;
		productDigit(num,product);
	}
	static void productDigit(int num, int product)
	{
		if(num==0)
		{
			System.out.println("product of digit is " +product+ " ");
			return;
		}
		productDigit(num/10, product*(num%10));
	}
}