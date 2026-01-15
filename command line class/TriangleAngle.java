public class TriangleAngle
{
	public static void main(String []x)
	{
		int A=Integer.parseInt(x[0]);
		int B=Integer.parseInt(x[1]);
		int angle=180-(A+B);
		
		System.out.println("Third angle are:" + angle);
	}
}