import java.util.*;
public class CountEvenOdd
{
	public static void main(String [] x )
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number");
		int num= sc.nextInt();
		int rev=0;
		while(num!=0)
		{
			int digit=num%10;
			rev=rev*10+digit;
			num=num/10;
		}
		System.out.println("Reverse number is" +rev);
		
	}
}