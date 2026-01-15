//vehicle problem


import java.util.*;
public class VehicleProblem
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter total number of vehicle");
		int tv=sc.nextInt();
		
		System.out.println("Enter total number of wheels");
		int tw=sc.nextInt();
		
		int f=(tw-2*tv)/2;
		int t=tv-f;
		
		System.out.println("number of fourwheeler are" +f);
		System.out.println("number of twowheeler are" +t);
	}
}