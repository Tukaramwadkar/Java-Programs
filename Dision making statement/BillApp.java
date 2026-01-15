//WAP tom input qty and rate from keybord and cslculste tis total 
//bill amd if the bill amount is greater than 10000 then give 10% discount on bill otherwise not bill.

import java.util.*;
public class BillApp
{
	public static void main(String [] x)
	{
		Scanner sc= new Scanner (System.in);
		int qty,rate,total;
		System.out.println("Enter quantity and rate");
		qty=sc.nextInt();
		rate=sc.nextInt();
		total=qty*rate;
		if (total>10000)
		{
			int dis=total*10/100;
			total=total-dis;
			
		}
		System.out.printf("total=%\n",total);
	}
}