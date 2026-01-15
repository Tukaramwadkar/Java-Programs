// check number is spy or not

public class SpyNumber
{
	public static void main(String [] x)
	{
		int num=1423;
		int sum=0;
		int product=1;
		int temp=num;
		while(temp!=0)
		{
			int digit=temp%10;
			sum=sum+digit;
			product=product*digit;
			
			temp=temp/10;
			
		}
		if(sum==product)
		{
			System.out.println("number is spy ");
		}
		else
		{
			System.out.println("number is not spy ");
		}
	}
}
			