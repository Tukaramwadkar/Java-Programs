public class ConvDay
{
	public static void main(String [] x)
	{
		int day=Integer.parseInt(x[0]);
		int year=day/365;
		int week=(day%365)%7;
		