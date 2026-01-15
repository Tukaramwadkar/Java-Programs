public class Reverse
{
	public static void main(String [] x)
	{
		int n=123;
		int rev=0;
		int d1=n%10;
		n=n/10;
		
		int d2=n%10;
		n=n/10;
		
		int d3=n;
		rev=(d1*100)+(d2*10)+d3;
		System.out.println(rev);
	}
}