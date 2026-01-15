/*
Q3. Problem:
Create a POJO class Car with fields: carId, model, fuelConsumed, and
 distanceTravelled. Store details of 5 cars using an array of objects.
 Perform the following operations:
Calculate the mileage of each car 
(mileage = distanceTravelled / fuelConsumed).
Find the car with the best mileage.
Display cars whose mileage is above the average mileage of all cars.
Why?
 Here you apply formula-based computation + comparison + filtering, 
 just like the employee salary example, but with a different real-world scenario.
*/

import java.util.*;
class Car
{
	private int carId;
	private String model;
	private int fuelConsumed;
	private int  distanceTravelled;
	
	public void setCarId(int carId)
	{
		this.carId=carId;
	}
	public int getCarId()
	{
		return carId;
	}
	public void setModel(String model)
	{
		this.model=model;
	}
	public String getModel()
	{
		return model;
	}
	public void setFuelconsumed(int fuelConsumed)
	{
			this.fuelConsumed=fuelConsumed;
	}
	public int getFuelconsumed()
	{
			return fuelConsumed;
	}
	public void setDistance(int distanceTravelled)
	{
			this.distanceTravelled=distanceTravelled;
	}
	public int getDistance()
	{
		return distanceTravelled;
	}
	
	public int getMileage()
	{	
		int mileage;
		return mileage=distanceTravelled/fuelConsumed;	 
	}
	
	
		
}
public class CarApp
{
		public static void main(String [] x)
		{
			Scanner sc=new Scanner(System.in);
			Car car[]=new Car[5];
			for(int i=0; i<car.length; i++)
			{
				System.out.println("Enter carId     model    fuelConsumed    distanceTravelled");
				
				car[i]=new Car();
				
				int carId=sc.nextInt();
				String model=sc.next();
				int fuelConsumed=sc.nextInt();
				int distanceTravelled=sc.nextInt();
				
				car[i].setCarId(carId);
				car[i].setModel(model);
				car[i].setFuelconsumed(fuelConsumed);
				car[i].setDistance(distanceTravelled);
				
			}
			System.out.println("===============================================================");
			System.out.println(" carId    model   fuelConsumed   distanceTravelled");
			for(int i=0; i<car.length; i++)
			{
					System.out.println(car[i].getCarId()+"         "+car[i].getModel()+"         "+car[i].getFuelconsumed()+"        "+car[i].getDistance());
			}
			
			System.out.println("-----------------------------------");
			System.out.println("Mileage of each car");
			for(int i=0; i<car.length; i++)
			{
				System.out.println("car model:" +car[i].getModel()+"   Mileage " +car[i].getMileage());
				
			}
			
			
			int totalMileage=0;
			for(int i=0;i<car.length; i++)
			{
				totalMileage+=car[i].getMileage();
			}
			
			System.out.println("----------------------------------");
			int Avgmileage=totalMileage/car.length;
			System.out.println("Average Mileage of car:"  +Avgmileage);
		
				
			
			int bestMileage=car[0].getMileage();
			Car bestCar=car[0];
			for(int i=1; i<car.length; i++)
			{
				if(car[i].getMileage()>bestMileage)
				{
					bestMileage=car[i].getMileage();
					bestCar=car[i];
				}
				
			}
			System.out.println("-----------------------------------------");
			System.out.println("best Mileage car:"  +bestCar.getModel()+ "with mileage" +bestMileage);
			
			
			System.out.println("-----------------------------------------");
			System.out.println("Cars above Average Mileage:");
			for(int i=0; i<car.length; i++)
			{
				if(car[i].getMileage()>Avgmileage)
				{
					System.out.println("Car Model :" +car[i].getModel()+"  Mileage" +car[i].getMileage());
				}
			}
		}
}
			
				
	
	
		
	