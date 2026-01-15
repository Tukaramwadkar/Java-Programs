// Q17.  Write a java program to check majority element of array. 

public class MajorityElement
{
    public static void main(String[] args) 
	{
        int a[] = {3, 3, 4, 2, 3, 3, 3};  
        int n = a.length;

        int majority = 0;

        for (int i = 0; i < n; i++) 
		{
            int count = 0;

            
            for (int j = 0; j < n; j++) 
			{
                if (a[i] == a[j]) 
				{
                    count++;
                }
            }

            
            if (count > n / 2) 
			{
                majority = a[i];
                break;
            }
        }

        if (majority != 0) 
		{
            System.out.println("Majority element is: " + majority);
        } else 
		{
            System.out.println("No Majority Element");
        }
    }
}
