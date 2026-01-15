// Check number is neon  number or not

public class NeonNumber 
{
	public static void main (String [] x)
	{
		int num=9;
		int square=num*num;
		int sum=0;
		
		while(square!=0)
		{
			sum+=square%10;
			square=square/10;
		}
		
		if(sum==num)
		{
			System.out.println("number is neon number");
		}
		else
		{
			System.out.println("number is not neon number");
		}
	}
}