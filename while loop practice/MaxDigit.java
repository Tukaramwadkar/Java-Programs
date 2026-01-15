//max digit
public class MaxDigit
{
	public static void main(String [] x)
	{
		int num=12359,max=0;
		
		while(num!=0)
		{
			int digit=num%10;
			if (digit>max)
				max=digit;
		    num=num/10;
		}
		System.out.println(max);
	}
}