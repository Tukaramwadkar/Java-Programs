// count number in digit

public class CountApp
{
	public static void main(String [] x)
	{
		int num=123;
		int count=0;
		
		while(num!=0)
		{
			num=num/10;
			count++;
		}
		System.out.println(count);
	}
}