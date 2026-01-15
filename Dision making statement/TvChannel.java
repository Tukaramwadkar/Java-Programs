// Q45.Chef is watching TV. The current volume of the TV is XX. 
//Pressing the volume up button of the TV remote increases the volume by 11 while
// pressing the volume down button decreases the volume by 11. The chef wants to 
// change the volume from XX to YY. Find the minimum number of button presses required
// to do so. 
//Input Format 
//•	The first line contains a single integer TT - the number of test cases. 
//Then the test cases follow. 
  
//•	The first and only line of each test case contains two integers XX and YY - the 
//initial volume and final volume of the TV. 


import java.util.*;
public class  TvChannel
{
	public static void main(String [] x)
	{
	
		Scanner sc=new Scanner(System.in);
		int T=sc.nextInt();

		for(int i=0; i<T; i++)
		{
			int X=sc.nextInt(0);
			int Y= sc.nextInt();
			
			int diff=Math.abs(Y-X);
			
			System.out.println(diff);
		}
	}
}

