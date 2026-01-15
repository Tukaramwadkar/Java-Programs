/*
Temperature Logger**

**Description:**

* Ask the user to enter daily temperatures.
* Use **continue** if the entered temperature is negative (invalid reading).
* Use **break** if the user enters "stop".
* Keep looping with do-while until break condition.

*/

import java.util.*;
public class TemperatureLogger
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		String temperature;
		double temp;
		
		do
		{
			System.out.println("Enter daily temperature (in celsius)");
			temperature=sc.next();
			
			if(temperature.equalsIgnoreCase("stop"))
			{
				System.out.println("Logging Stoped");
				break;
			}
			
			temp=Double.parseDouble(temperature);
			if(temp<0)
			{
				System.out.println("Invalid Reading");
				continue;
			}
			System.out.println("Temperature recorded:" +temp+  "celsius");
		}
		while(true);
	}
}
	
		