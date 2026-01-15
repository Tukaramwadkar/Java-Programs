//sum of digit of number

public class SumDigitApp
{
	public static void main(String [] x)
	{
		int sum=0;
		int num=123;
		while(num!=0)
		{	
			sum=sum+num%10;
			num=num/10;
		}
		System.out.println(sum);
	}
}
			