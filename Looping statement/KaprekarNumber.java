//Q.44 check given number is kaprekar number

public class KaprekarNumber
{
	public static void main(String [] x)
	{
		int num=9;
		int square=num*num;
		int temp=0;
		int sum=0;
		
		while(square!=0)
		{
			int digit=square%10;
			temp=square/10;
			sum=temp+digit;
		}
		if (sum==num)
		{
			System.out.println("number is kaprekar");
		}
		else
		{
			System.out.println("number is not kaprekar");
		}
	}
}
		