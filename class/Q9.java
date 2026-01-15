/*
9. Convert Celsius to Fahrenheit 
● Create a class TemperatureConverter with a method 
convertToFahrenheit that converts a Celsius value to Fahrenheit. 
● Explanation: Demonstrates unit conversion logic.
*/


import java.util.*;
class TemperatureConverter
{
	void convertToFahrenheit(double cel)
	{
		double fahrenheittemp=(cel*9/5)+32;
		System.out.println("temperature in fahrenheit is " +fahrenheittemp);
	}
}
public class Q9
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter temperature in celsius");
		double cel=sc.nextDouble();
		
		TemperatureConverter s1=new TemperatureConverter();
		s1.convertToFahrenheit(cel);
	}
}