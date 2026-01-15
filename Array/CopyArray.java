//WAP to copy one array to another array.

public class CopyArray
{
	public static void main(String [] x)
	{
		int a[]={10,20,30,40,50};
		
		int b[]=new int [a.length];
		
		for(int i=0; i<a.length; i++)
		{
			b[i]=a[i];
		}
		
		System.out.println("Original array");
		for(int i=0;i<a.length; i++)
		{
			System.out.println(a[i]+ " ");
		}
		
		System.out.println("Copied Array");
		for(int i=0; i<b.length;i++)
		{
			System.out.println(b[i] + " ");
		}
	}
}

		
		