// Q.32 WAP of the candy in jar

import java.util.*;
public class CandyAPP
{
	public static void main(String [] x)
	{
		int m,n=10, k=5;
		Scanner sc=new Scanner (System.in);
		System .out.println("Enter the required candy:");
		m=sc.nextInt();
		if(m>k || m<=0)
		{
		System.out.println("Enter valid");
		}
		else
		{
		System.out.println("candy serves " +m);
		System.out.println("candy that are remian in" +(n-m));
		}
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac CandyAPP.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java CandyAPP
Enter the required candy:
12
Enter valid

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java CandyAPP
Enter the required candy:
5
candy serves 5
candy that are remian in5

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java CandyAPP
Enter the required candy:
8
Enter valid