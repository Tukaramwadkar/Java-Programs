public class CalInterest
{
	public static void main(String[] x)
	{
		int P=Integer.parseInt(x[0]);
		int R=Integer.parseInt(x[1]);
		int T=Integer.parseInt(x[2]);
		float simpleinterest=(float)P*R*T/100;
		System.out.println("Simple Interest:" +simpleinterest);
	}
}

//output
C:\Program Files\Java\jdk-21\bin>javac CalInterest.java

C:\Program Files\Java\jdk-21\bin>java CalInterest 1000 2 2
Simple  Interest:40.0