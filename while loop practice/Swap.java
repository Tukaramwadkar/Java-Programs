public class Swap
{

	public static void main(String [] x)
	{
		int a=Integer.parseInt(x[0]);
		int b=Integer.parseInt(x[1]);
		
		int temp=a;
		a=b;
		b=temp;
		
		System.out.println("After swapping a & b:" +a+ +b);
	}
}