// Q45.Chef is watching TV. The current volume of the TV is XX. Pressing the volume
// up button of the TV remote increases the volume by 11 while pressing the volume
// down button decreases the volume by 11. The chef wants to change the volume 
//from XX to YY. Find the minimum number of button presses required to do so. 



import java.util.*;
public class PressButton
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter intial volume");
		int a=sc.nextInt();
		
		System.out.println("Enter final volume");
		int b=sc.nextInt();
		
		if(a<b)
		{
		int c=b-a;
		System.out.println("you need press button"  +c+  "times to increse volume");
		}
		else if(a>b)
		{
		int d=a-b;
		System.out.println("you need  press down button"   +d+ "times to decreases volume");
		}
		else
		{
		System.out.println("Invalid ");
		}
	}
}
		