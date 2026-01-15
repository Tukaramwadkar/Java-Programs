public class Conversion1
{
	public static void main(String [] x)
	{
		int sec=Integer.parseInt(x[0]);
		
		int hour=sec/3600;
		int min=(sec%3600)/60;
		int second=sec%60;
		
		
		System.out.println("Hour" +hour);
		System.out.println("Minute" +min);
		System.out.println("Second" +second);
	}
}

//output
C:\Program Files\Java\jdk-21\bin>javac Conversion.java

C:\Program Files\Java\jdk-21\bin>java Conversion 3600
Minute60
Hour1.0