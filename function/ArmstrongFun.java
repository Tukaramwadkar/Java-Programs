//5. Write a function to check if a number is an Armstrong number. 
import java.util.*;
public class ArmstrongFun
{
/*
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number to check");
		int num=sc.nextInt();
		isArmstrong(num);
	}
	static void isArmstrong(int num)
	{
		int sum=0;
		int original=num;
		int digits=String.valueOf(num).length();
		while(num!=0)
		{
			int digit=num%10;
			sum+=Math.pow(digit,digits);
			num/=10;
		}
		if(sum==original)
		{
			System.out.println("number is Armstrong num");
		}
		else
			System.out.println("number is not Armstrong num");
	}
}
*/

	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number to check");
		int num=sc.nextInt();
		int original=num;
		int res=isArmstrong(num);
		if(res==original)
		{
			System.out.println("number is Armstrong num");
		}
		else
			System.out.println("number is not Armstrong num");
	}
	static int isArmstrong(int num)
	{
		int sum=0;
		int digits=String.valueOf(num).length();
		while(num!=0)
		{
			int digit=num%10;
			sum+=Math.pow(digit,digits);
			num/=10;
		}
		return sum;
	}
}