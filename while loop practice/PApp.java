//check number is palindrome
public class PApp
{
	public static void main(String []x)
	{
		int num=121;
		int rem=0;
		int rev=0;
		int original=num;
		
		while(num!=0)
		{
			rem=num%10;
			num=num/10;
			rev=rev*10+rem;
		}	
		if(rev==original)
		{
			System.out.println("number is palindrome");
		}
		else
		{
			System.out.println("number is not palindrome");
		}
		
	}
}