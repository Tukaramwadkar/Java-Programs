//check given number is Happy number or not
public class HappyNumber
{
	public static void main(String [] x)
	{
		int num=10;
		int temp=num;
		
		while(temp!=1 && temp!=4)
		{
			int sum=0;
			while(temp>0)
			{
				int digit=temp%10;
				sum=sum+digit*digit;
				temp=temp/10;
				
			}
			temp=sum;
		}
		
		if(temp==1)
		{
			System.out.println(num+ "is a Happy number");
		}
		else
		{
			System.out.println(num+ "is not happy number");
		}
	}
}
