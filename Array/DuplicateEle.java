//8.Write a program to find the duplicate elements in an array.

public class DuplicateEle
{
	public static void main(String [] x)
	{
		int a[]={1,2,3,2,4,5};
		
		for(int i=0; i<a.length; i++)
		{
			boolean flag=false;
			for(int j=i+1; j<a.length; j++)
			{
				if(a[i]=a[j])
				{
					flag=true;
					System.out.printf("Index of (%d,%d)", i,j);
					break;
				}
			}
		}
		if(flag)
		{
			System.out.println("Duplicate found");
		}
		else
		{
			System.out.println("Not Duplicate found");
		}
	}
}