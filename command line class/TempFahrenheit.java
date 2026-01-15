
/*
public class TempFahrenheit
{
	public static void main(String [] x)
	{
		double celsius = Double.parseDouble(x[0]);
		double fahrenheit= (double)(celsius*9/5)+32;
		
		System.out.println("Temp in fahrenheit" + fahrenheit);
	}
}
*/



public class TempCelsius
{
	public static void main(String [] x)
	{
		double fahrenheit= Double.parseDouble(x[0]);
		double celsius= (double)(fahrenheit-32)*5/9;
		
		System.out.println("Temp in celsius" + celsius);
	}
}