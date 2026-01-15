//print square pattern form *
public class StarSquare
{
	public static void main(String[] x)
	{
		int i=1;
		while(i<=5)
		{
			int j=1;
			while(j<=5)
			{
				System.out.print("* ");
				j++;
			}
			System.out.println();
			i++;
		}
	}
}
