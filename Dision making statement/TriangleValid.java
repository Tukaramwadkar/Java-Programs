//Write java program to check whether a traingle is valid or not

import java.util.*;
public class TriangleValid
{
	public static void main(String[] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first angle");
		int A=sc.nextInt();
		
		System.out.println("Enter second angle");
		int B=sc.nextInt();
		
		System.out.println("Enter third angle");
		int C=sc.nextInt();
		
		int total=A+B+C;
		
		if(total==180)
		{
		System.out.println("Triangle is Valid");
		}
		else
		{
		System.out.println("Triangle is not Valid");
		}
	}
}


//output 

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac TriangleValid.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java TriangleValid
Enter first angle
45
Enter second angle
45
Enter third angle
90
Triangle is Valid

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java TriangleValid
Enter first angle
65
Enter second angle
45
Enter third angle
70
Triangle is Valid

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java TriangleValid
Enter first angle
34
Enter second angle
45
Enter third angle
56
Triangle is not Valid