/*
Train Ticket Booking**

**Description:**

* Ask the user to select a seat number.
* If seat is already booked (use a sample booked seat list), **continue** to ask again.
* If the user enters "exit", **break** the loop.
* Use a do-while loop to keep asking until a valid seat is booked.
*/


import java.util.*;
public class SeatBooking
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		
		do
		{
			System.out.println("Enter seat number for booking between (1-10)");
			String seat=sc.next();
			
			if(seat.equals("2") || seat.equals("4") || seat.equals("6"))
			{
				System.out.println("Seats are already booked! please entered next number");
				continue;
			}
			if(seat.equals("exit"))
			{
				break;
			}
			else
			{
				System.out.println("Seat are book successfully!");
			}
			
		}
		while(true);
	}
}

			 
			