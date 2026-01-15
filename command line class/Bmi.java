public class Bmi
{
	public static void main(String [] x)
	{
		double w=Double.parseDouble(x[0]);
		double h=Double.parseDouble(x[1]);
		
		int bmi=w/(h*h);
		
		System.out.println(" BMI are:" +bmi);
	}
}