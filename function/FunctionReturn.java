// Function retrun 

import java.util.*;
public class FunctionReturn
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number from keyboard");
		int num=sc.nextInt();
		
		int res=getCube(num);
		System.out.println("Cube is " +res);
	}
	public static int getCube(int num)
	{
		int result=num*num*num;
		return result;
	}
}