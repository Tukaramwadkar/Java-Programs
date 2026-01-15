public class MintoHr
{
	public static void main(String []x)
	{
		int Min=Integer.parseInt(x[0]);
		int hr= Min/60;
		int M= Min%60;
		
		System.out.println("In hour:" +hr+ "In Minutes:" +M);
	}
}

//output
C:\Program Files\Java\jdk-21\bin>javac MintoHr.java

C:\Program Files\Java\jdk-21\bin>java MintoHr 534
In hour:8In Minutes:54
