// sum of digit

public class SumDigit
{
	public static void main(String [] x)
	{
		int num=12345, sum=0;
		
		while(num!=0)
		{
			int digit=num%10;
			sum=sum+digit;
			num=num/10;
		}
		System.out.println(sum);
	}
}