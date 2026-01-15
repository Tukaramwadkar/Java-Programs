public class SquareSquareRoot
{
	public static void main(String[]x)
	{
		int num=Integer.parseInt(x[0]);
		int Sq=num*num;
		
		double Sqroot= (double) Math.sqrt(num);
		
		System.out.println("Square are:" +Sq+ "SquareRoot are:" +Sqroot);
	
	}
}

//output
C:\Program Files\Java\jdk-21\bin>javac SquareSquareRoot.java

C:\Program Files\Java\jdk-21\bin>java SquareSquareRoot 4
Square are:16SquareRoot are:2.0