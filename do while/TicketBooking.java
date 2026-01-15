/*
Train Ticket Booking**

**Description:**

* Ask the user to select a seat number.
* If seat is already booked (use a sample booked seat list), **continue** to ask again.
* If the user enters "exit", **break** the loop.
* Use a do-while loop to keep asking until a valid seat is booked.
*/

import java.util.*;
public class TicketBooking
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		int[] bookedSeats={2,5,8};
		int seatNumber;
		
		do
		{
			System.out.println("Enter seat number(1-10) or type 0 to exit:");
			seatNumber=sc.nextInt();
			
			if(seatNumber==0)
			{
				System.out.println("Exiting booking system...");
				break;
			}
			for(int i=0; i<bookedSeats.length; i++){
				if(seatNumber==bookedSeats[i])
				{
					System.out.println("Seat already booked!Try another.");
					break;
				}
			}
			if(seatNumber<1 || seatNumber>10)
			{
				System.out.println("Invalid seat number");
			}
				System.out.println("Seat " +seatNumber+   "booked successfully!");
				break;
			
		}
		while(true);
	}
}