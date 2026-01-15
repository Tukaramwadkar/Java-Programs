import java.util.*;
public class DivisibleNumber
{
	public static void main(String [] x)
	{
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter number here");
		int num=scanner.nextInt();
		
		String result=(num%5==0)? " divisible 5" : (num%11==0)? "divisible 11" : "Not divisible";
     
		System.out.println("the number is " +result);
	}

}