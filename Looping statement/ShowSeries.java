//Display following series
//2 729 4 512 6 343 8 216 10 125 12 64 14 27 16 8 18 1
public class ShowSeries
{
	public static void main(String [] x)
	{
		int i=2;
		int j=9;
		
		while(i<=18 && j>=1)
		{
			System.out.print(i + " ");
			System.out.print((j*j*j)+ " ");
			i=i+2;
			j--;
		}
	}
}