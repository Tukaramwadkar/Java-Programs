public class InchestoCentimeter
{
	public static void main(String[] x)
	{
		int inch=Integer.parseInt(x[0]);
		double Centimeter= (double)inch*2.54;
		
		System.out.println("In Centimeter:" +Centimeter);
	}
}


//output
C:\Program Files\Java\jdk-21\bin>javac InchestoCentimeter.java

C:\Program Files\Java\jdk-21\bin>java InchestoCentimeter 3
In Centimeter:7.62
