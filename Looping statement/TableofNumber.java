//print multiplication table 


import java.util.*;
public class TableofNumber
{
	public static void main(String[] x)
	{
		Scanner sc=new Scanner(System.in);
		int no,sum=0,i;
		System.out.println("Enter number here");
	    no=sc.nextInt();
		i=1;
		while(i<=10)
		{ 
			System.out.printf(" %d + %d",sum,no);
			sum=sum+no;  
			System.out.printf(" =%d\n",sum);
			i++;
			
		}
	}
}
	
	
	
	
//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>javac TableofNumber.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>java TableofNumber
Enter number here
4
 0 + 4 =4
 4 + 4 =8
 8 + 4 =12
 12 + 4 =16
 16 + 4 =20
 20 + 4 =24
 24 + 4 =28
 28 + 4 =32
 32 + 4 =36
 36 + 4 =40
