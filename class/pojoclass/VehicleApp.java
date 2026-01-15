/*
8. Vehicle Fuel Efficiency
Task:
 Create a Vehicle class with fields: model, mileage, and fuelCapacity.
 In the main method:
Create a Vehicle object.
Calculate how far the vehicle can travel (mileage * fuelCapacity) and print the result.
Explanation:
 This reinforces using object fields for calculations.
*/
import java.util.*;
class Vehicle
{
	private String model;
	private double mileage;
	private double fuelCapacity;
	
	public void setModel(String model)
	{
		this.model=model;
	}
	public String getModel()
	{
		return model;
	}
	
	public void setMileage(double mileage)
	{
		this.mileage=mileage;
	}
	public double getMileage()
	{
		return mileage;
	}
	
	public void setFuelCapacity(double fuelCapacity)
	{
		this.fuelCapacity=fuelCapacity;
	}
	public double getFuelCapacity()
	{
		return fuelCapacity;
	}
	double calculateRange()
	{
		return mileage*fuelCapacity;
	}
	
}
public class VehicleApp
{
	public static void main(String [] x)
	{
		Vehicle v1[]=new Vehicle[3];
		for(int i=0; i<v1.length;i++)
		{
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter Vehicle: Model   Mileage  FuelCapacity");
			v1[i]=new Vehicle();
			String model=sc.nextLine();
			double mileage=sc.nextDouble();
			double fuelCapacity=sc.nextDouble();
			
			v1[i].setModel(model);
			v1[i].setMileage(mileage);
			v1[i].setFuelCapacity(fuelCapacity);
			
		}
		
		System.out.println("========================================================");
		System.out.println("Model   Mileage    FuelCapacity     Travel");
		for(int i=0; i<v1.length; i++)
		{
			System.out.println(v1[i].getModel()+"      "+v1[i].getMileage()+"       "+v1[i].getFuelCapacity()+"        "+v1[i].calculateRange()+"km/hr");
		}
	}
}
		

	