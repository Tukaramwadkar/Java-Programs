import java.util.*;
public class SumDigit
{
	public static void main (String [] x)
	{
		Scanner scanner= new Scanner(System.in);
		System.out.println("Enter num");
		int num=scanner.nextInt();
		
		int rev=0;
		int sum=0;
		int d1=num%10;
		num=num/10;
		
		int d2=num%10;
		num=num/10;
		
		int d3=num;
		
		sum=d1+d2+d3;
		
		System.out.println("Sum of number is" +sum);
	}
}