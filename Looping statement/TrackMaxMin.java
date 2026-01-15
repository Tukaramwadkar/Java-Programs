//track digit are max or min

public class TrackMaxMin 
{	public static void main(String [] x)
	{
		int num=123;
		int max=1;
		
		
		while(num!=0)
		{
			int digit=num%10;
			
			
			if(digit>max)
			{
			
				System.out.println("number is max" +digit);
			}
			else
			{
				System.out.println("number is min" +digit);
			}
			num=num/10;
		}
		
		
	}
}
