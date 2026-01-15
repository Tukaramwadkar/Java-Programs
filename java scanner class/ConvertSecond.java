import java.util.*;
public class ConvertSecond
{
	public static void main(String [] x)
	{
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Second:");
		int sec=scanner.nextInt();
		
		int min=sec/60;
		float hr=(float)min/60;
		int Sec= min%60;
		 
		System.out.println("Minute are:" +min);
		System.out.println("Hour are:" +hr);
		System.out.println("Second are:"+Sec);

	}
}
		
		
		
		
		
		

		
		
		
	