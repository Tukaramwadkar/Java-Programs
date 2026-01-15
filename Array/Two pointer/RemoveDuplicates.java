//Q .5 Remove Duplicates from Sorted Array Remove duplicates from a sorted
 //array using two pointers and return new length.


public class RemoveDuplicates
{
	public static void main(String [] x)
	{
		int a[]={1,1,2,2,3,4,4,5};
		int n=a.length;
		
		int i=0;
		
		for(int j=1; j<n; j++)
		{
			if(a[j]!=a[i])
			{
				i++;
				a[i]=a[j];
			}
		}
		int newLength=i+1;
		
		System.out.println("New length=" +newLength);
		System.out.println("Array after removing duplicates:");
		for(int k=0; k<newLength; k++)
		{
			System.out.print(a[k]+ " ");
		}
	}
}