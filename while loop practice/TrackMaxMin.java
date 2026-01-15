//track digit are max or min

public class TrackMaxMin 
{	public static void main(String [] x);
	{
		int num=123;
		int max;
		
		while(num!=0)
		{
			int digit=num%10;
			if(digit>max)
			{
				max=digit;
			num=num/10;
		}
		System.out.println(max);
	}
}
