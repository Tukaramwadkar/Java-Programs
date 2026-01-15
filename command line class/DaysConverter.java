import java.util.Scanner;

public class DaysConverter 
{
    public static void main(String[] args) 
	{
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter total number of days: ");
        int totalDays = scanner.nextInt();

        int years = totalDays / 365;
        int remainingDays = totalDays % 365;
		int month=remainingDays/30;
		int remainingmonthdays=remainingDays%30;
		int weeks = remainingmonthdays/7;
        int days = remainingDays % 7;

        System.out.println("Equivalent time:");
        System.out.println("Years : " + years);
		System.out.println("month:"    +month);
        System.out.println("Weeks : " + weeks);
        System.out.println("Days  : " + days);
    }
}


