//Q.4 Merge Two Sorted Arrays (No Extra Space) Merge two sorted arrays in-place 
 //using the two-pointer method.

import java.util.*;

public class MergeSortedArrays 
{
    public static void main(String[] args) 
	{
        int arr1[] = {1,3,5,7};
        int arr2[] = {0,2,6,8,9};

        int n = arr1.length;
        int m = arr2.length;

        for(int i=0; i<n; i++)
		{
			if(arr1[i]>arr2[0])
			{
				int temp=arr1[i];
				arr1[i]=arr2[0];
				arr2[0]=temp;
			
			
				int first=arr2[0];
				int k;
				for(k=1; k<m && arr2[k] < first; k++)
				{
					arr2[k-1]=arr2[k];
				}
				arr2[k-1]=first;
			}
		}	
        System.out.println("Array 1: " + Arrays.toString(arr1));
        System.out.println("Array 2: " + Arrays.toString(arr2));
    }
}
