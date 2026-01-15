import java.util.*;
public class NumberPosition
{
	public static void main(String [] x)
	{
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter number here:");
		int num=scanner.nextInt();
	
		String result=(num>0)? "Number is positive" : (num<0)? "Number is negative" :"zero number";
	
		System.out.println("the" +result);
	}
}