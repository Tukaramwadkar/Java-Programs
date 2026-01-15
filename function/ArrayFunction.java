//Array passing in fumction
import java .util.*;
public class ArrayFunction 
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter num");
		int num=sc.nextInt();
		
		int r[]=getValue(num);
		System.out.println("Result is " +r[0]+ "\t" +r[1]);
	}
	public static int[] getValue(int num)
	{
		int a[]=new int[2];
		int sq=num*num;
		int cb=num*num*num;
		a[0]=sq;
		a[1]=cb;
		return a;
	}
}