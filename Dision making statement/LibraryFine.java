//Q43. Calculate fine for library book return: 
//● Input: Number of days late 
//● Logic: 
//○ Up to 5 days → ₹2/day 
//○ 6–10 days → ₹3/day 
//○ 11–30 days → ₹5/day 
//○ More than 30 days → Membership canceled + ₹500 fine ● Output: Total fine + membership status. 


import java.util.*;
public class LibraryFine
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Number of days late:");
		int daysLate=sc.nextInt();
		
		int fine=0;
		String membershipstatus="Active";
		
		if(daysLate<=5)
		{
		fine=daysLate*2;
		}
		else if(daysLate<=10)
		{
		fine=daysLate*3;
		}
		else if(daysLate<=30)
		{
		fine=daysLate*5;
		}
		else
		{
		fine =500;
		membershipstatus="Cancelled";
		}
		
		System.out.println("Total fine: Rs " +fine);
		System.out.println("Membership status:" +membershipstatus);
		
	}
}

//output

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac LibraryFine.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java LibraryFine
Number of days late:
4
Total fine: Rs 8
Membership status:Active

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java LibraryFine
Number of days late:
10
Total fine: Rs 30
Membership status:Active

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java LibraryFine
Number of days late:
32
Total fine: Rs 500
Membership status:Cancelled