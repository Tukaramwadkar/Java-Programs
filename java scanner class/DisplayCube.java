import java.util.*;
public class DisplayCube
{
	public static void main(String []x)
	{
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter number here");
		int num=scanner.nextInt();
		
		int cube=num*num*num;
		
		System.out.println("Cube of number is" +cube);
	}
}