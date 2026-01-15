// Find first negative number in every window using Sliding Window (Simple Version)
import java.util.*;

public class FirstNegative {
    public static void main(String[] x) {
        Scanner sc = new Scanner(System.in);

        int a[] = new int[9];
        int n = a.length;

        int k = 3;

        System.out.println("Enter value in array:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Display array:");
        for (int i = 0; i < n; i++) {
            System.out.printf("a[%d] ----> %d\n", i, a[i]);
        }

        
        for (int i = 0; i <= n - k; i++) {
            boolean flag = false;

          
            System.out.print("Window [");
            for (int j = i; j < i + k; j++) {
                System.out.print(a[j]);
                if (j < i + k - 1) System.out.print(", ");
            }
            System.out.print("] ---> ");

            
            for (int j = i; j < i + k; j++) {
                if (a[j] < 0) {
                    System.out.println("First Negative = " + a[j]);
                    flag = true;
                    break;
                }
            }

            if (!flag) {
                System.out.println("First Negative = 0");
            }
        }
    }
}
