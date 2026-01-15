//Q50. A study has shown that playing a musical instrument helps in increasing one's IQ by 77 points. Chef knows he can't beat Einstein in physics, but he wants to try to beat him in an IQ competition. 
//You know that Einstein had an IQ of 170170, and Chef currently has an IQ of XX. 
//Determine if, after learning to play a musical instrument, Chef's IQ will become strictly greater than Einstein's. Print "Yes" if it is possible for Chef to beat Einstein, else print "No" (without quotes). 
//You may print each character of the string in either uppercase or lowercase (for example, the strings yEs, yes, Yes, and YES will all be treated as identical). 



import java.util.*;
public class IQCompetion
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		
		int chef=sc.nextInt();
		
		
		
		if(chef+7>170)
		{
		System.out.println("Yes");
		}
		else
		{
		System.out.println("No");
		}
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac IQCompetion.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java IQCompetion
180
Yes

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java IQCompetion
200
Yes

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java IQCompetion
120
No