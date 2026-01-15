

import java.util.*;
public class CheckPerfectSquare
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number ");
		int num=sc.nextInt();
		
		double sqrt=Math.sqrt(num);
		String result=(sqrt==(int)sqrt)? "Perfect Square": "Not perfect square";
		
		System.out.println(result);
	}
}