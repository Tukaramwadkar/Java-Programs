//Q47. Ezio can manipulate at most XX number of guards with the apple of Eden. 
//Given that there are a YY number of guards, predict if he can safely manipulate all 
//of them. 
//Input Format 
//The first line will contain TT, the number of test cases. Then the test cases follow. 
//Each test case contains a single line of input, two integers XX and YY. Output 
//Format 
//For each test case, print text {YES} YES if it is possible for Ezio to manipulate all
// the guards. Otherwise, print text {NO} NO. 


import java.util.*;
public class GuardsApple
{
	public static void main(String[] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("number of guards");
		int guards=sc.nextInt();
		
		System.out.println("number of apple");
		int apple=sc.nextInt();
		
		if(apple>guards &&  apple%guards==0)
		{
		System.out.println("Yes");
		}
		else if(apple==guards)
		{
		System.out.println("yes");
		}
		else
		{
		System.out.println("No");
		}
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac GuardsApple.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java GuardsApple
number of guards
4
number of apple
8
Yes

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java GuardsApple
number of guards
12
number of apple
12
yes

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java GuardsApple
number of guards
3
number of apple
2
No

		
		