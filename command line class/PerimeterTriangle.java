public class PerimeterTriangle
{
	public static void main(String [] x)
	{
		int side1=Integer.parseInt(x[0]);
		int side2=Integer.parseInt(x[1]);
		int side3=Integer.parseInt(x[2]);
		
		int Perimeter=side1+side2+side3;
		
		System.out.println("Perimeter of Triangel is:" +Perimeter);
	}
}

// output
C:\Program Files\Java\jdk-21\bin> javac PerimeterTriangle.java

C:\Program Files\Java\jdk-21\bin>java PerimeterTriangle 4 6 8
Perimeter of Triangel is:18