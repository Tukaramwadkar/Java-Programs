public class ComInterest
{
	public static void main(String [] x)
	{
		int p=Integer.parseInt(x[0]);
		int r=Integer.parseInt(x[1]);
		int n=Integer.parseInt(x[2]);
		int t=Integer.parseInt(x[3]);
		float A=(float) (p*(1+r/n)^(n*t));
		System.out.println("Compound Interest:"+A);
	}
	
}
		