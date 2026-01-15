

import java.util.*;
public class VehicleProblem1
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter total number of vehicle");
		int tv=sc.nextInt();
		
		System.out.println("Enter total number of wheels");
		int tw=sc.nextInt();
		
		if(tw%2 !=0 || tw<2*tv || tw>4*tv)
		{
			System.out.println("invalid input!");
		}
		else
		{
			int f=(tw-2*tv)/2;
			int t=tv-f;
			System.out.println("Two-wheelers" +t);
			System.out.println("four-wheelers" +f);
		}
	}
}