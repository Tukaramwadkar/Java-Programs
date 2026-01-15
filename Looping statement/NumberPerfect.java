//Check number is perfect
public class NumberPerfect
{
	public static void main (String [] x)
	{
		int sum=0;
		int num=6;
		int i=1;
		while(i<num)
		{
			if(num%i==0)
			{
				sum=sum+i;
				
				i++;
			}
		if(sum==num) 
		{
			System.out.println("number is perfect number");
		}
		else
		{
			System.out.println("number is not perfect number");
		}
		
		}
	}
}