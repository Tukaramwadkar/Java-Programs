// reverse number

public class ReverseNumberApp
{
	public static void main(String [] x)
	{
		int num=124;
		int rev=0;
		int temp=num;
		while(num!=0)
		{
			rev=rev*10+num%10;
			num=num/10;
		}
		if(temp==rev)
		{
			System.out.println("num is palindrome");
		}
		else
		{
			System.out.println("num is not palindrome");
		}
		
		System.out.println(rev);
	
	}
}

			