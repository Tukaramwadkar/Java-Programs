//count digit
public class CountDigit
{
	public static void main (String [] x)
	{
		int num=1235657;
		int count=0;
		while(num!=0)
		{
			count++;
			num=num/10;
		}
		System.out.println(count);
	}
}