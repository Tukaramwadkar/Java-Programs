public class FahrenheitToCelsius {
    public static void main(String[] x) {
        
        double fahrenheit = Double.parseDouble(x[0]);
		double celsius = (double)fahrenheit - 32 * 5 / 9;

        
        System.out.printf("Temperature in Celsius: %.2f°C\n", celsius);
    }
}