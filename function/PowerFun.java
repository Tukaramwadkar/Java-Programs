//find power of number

import java.util.*;
public class PowerFun
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter base and index");
		int base=sc.nextInt();
		int index=sc.nextInt();
		
		int res=getPower(base,index);
		System.out.printf("power is %d\n", res);
	}
	public static int getPower(int base, int index)
	{
		int p=1;
		for(int i=1; i<=index; i++)
		{
			p=p*base;
		}
		return p;
	}
}