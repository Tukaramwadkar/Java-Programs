public class ConvertCen
{
	public static void main(String [] x)
	{
		int cm=Integer.parseInt(x[0]);
		
		double Kmeter=cm/10000;
		double meter=cm/100;
		
		
		
		System.out.println("Length in Kilometer" + Kmeter);
		System.out.println("Lenght in Meter" + meter);
	}
}

