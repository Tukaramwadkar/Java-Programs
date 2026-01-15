// Q17.  Write a java program to check majority element of array. 

public class MajorityElement
{
    public static void main(String[] args) 
	{
        int arr[] = {3, 4, 4, 2, 4, 0, 4};  
        int n = arr.length;

        int majority = -1;

        for (int i = 0; i < n; i++) 
		{
            int count = 0;

            
            for (int j =0; j < n; j++) 
			{
                if (arr[i] == arr[j]) 
				{
                    count++;
                }
            }

            
            if (count > 3) 
			{
                majority = arr[i];
                break;
            }
        }

        if (majority != -1) 
		{
            System.out.println("Majority element is: " + majority);
        } else 
		{
            System.out.println("No Majority Element");
        }
    }
}
