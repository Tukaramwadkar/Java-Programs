//count even odd digit

public class EvenOddCount
{
	public static void main(String [] x)
	{
		int num=12345, even=0, odd=0;
		
		while(num!=0)
		{
			int digit=num%10;
			
			if (digit%2==0)
			{
				even++;
			}
			else
			{
				odd++;
			}
			num=num/10;
		}
		System.out.println(even);
		System.out.println(odd);
	}
}
	
