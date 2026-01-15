//WAP  to merge two array and display it

public class MergeArray
{
	public static void main(String [] x)
	{
		
		int a[]={2,4,6,8,9};
		
		
		int b[]={1,7,5};
		
		int merge[]=new int[a.length+b.length];
		for(int i=0; i<a.length; i++)
		{
			merge[i]=a[i];
		}
		for(int i=0; i<b.length; i++)
		{
			merge[a.length+i]=b[i];
		}
		
		System.out.println("Merge Array");
		for(int i=0; i<merge.length; i++)
		{
			System.out.print(merge[i]+ " ");
		}
	}
}