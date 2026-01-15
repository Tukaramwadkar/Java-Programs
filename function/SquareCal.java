

import java.util.*;
public class SquareCal
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number here");
		int num=sc.nextInt();
		int res=calSquare(num);
		System.out.println("square of number is " +res);
	}
	public static int calSquare(int val)
	{
		int square=val*val;
		return square;
	}
}
