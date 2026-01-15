//Q18. Write a java program to remove duplicates values of array.

public class RemoveDuplicatesApp
{
  /*  public static void main(String[] args) 
	{
        int a[] = {1, 2, 3, 2, 4, 3, 5, 1};  
        int n = a.length;

        System.out.print("Original Array: ");
        for (int i = 0; i < n; i++) 
		{
            System.out.print(a[i] + " ");
        }
        System.out.println();

        
        int newArr[] = new int[n];  
        int newLength = 0;

        for (int i = 0; i < n; i++) 
		{
            boolean isDuplicate = false;

            
            for (int j = 0; j < newLength; j++) 
			{
                if (a[i] == newArr[j]) 
				{
                    isDuplicate = true;
                    break;
                }
            }

            
            if (!isDuplicate) 
			{
                newArr[newLength] = a[i];
                newLength++;
            }
        }

        
        System.out.print("Array after removing duplicates: ");
        for (int i = 0; i < newLength; i++) 
		{
            System.out.print(newArr[i] + " ");
        }
    }
}
*/





    public static void main(String[] args) 
	{
        int a[] = {1, 2, 3, 2, 4, 3, 5, 1};
        int n = a.length;

        for (int i = 0; i < n; i++) 
		{
            for (int j = i + 1; j < n; j++) 
			{
                if (a[i] == a[j]) 
				{
                    
                    for (int k = j; k < n - 1; k++) 
					{
                        a[k] = a[k + 1];
                    }
                    n--;   
                    j--;   
                }
            }
        }

        
        System.out.print("Array after removing duplicates: ");
        for (int i = 0; i < n; i++) 
		{
            System.out.print(a[i] + " ");
        }
    }
}
