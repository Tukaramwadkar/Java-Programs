// small digit

public class SmallDigit
{
	public static void main(String [] x)
	{
		int num=359, small=9;
		
		while(num!=0)
		{
			int digit=num%10;
			if (digit<9)
				small=digit;
			num=num/10;
		}
		System.out.println(small);
	}
}