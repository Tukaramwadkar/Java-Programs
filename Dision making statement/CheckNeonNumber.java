
import java.util.*;
public class CheckNeonNumber
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number ");
		int num=sc.nextInt();
		int sum=0;
		
		int square=num*num;
		int first=square/10;
		int last=square%10;
		sum=first+last;
		
		if(sum==num)
		{
			System.out.println("number is neon");
		}
		else
		{
			System.out.println("number is not neon");
		}
	}
}
