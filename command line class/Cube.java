public class Cube
{
	public static void main(String [] x)
	{
		int val=Integer.parseInt(x[0]);
		int cube=val*val*val;
		
		System.out.println("Cube of value is" +cube);
	}
}

//output
C:\Program Files\Java\jdk-21\bin>javac Cube.java

C:\Program Files\Java\jdk-21\bin>java Cube 4
Cube of value is64