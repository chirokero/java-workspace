package chapter09.shipping;

import java.io.PrintStream;

public class FuelNeedsReport{
	public void generateText(PrintStream output){
		Company c = Company.getCompany();
		Vehicle v;
		double fuel;
		double total_fuel=0.0;

		for (int i=0;i<c.getFleetSize();i++){
			v = c.getVehicle(i);
			fuel = v.caldFuelNeeds();
			output.printf("Vehicle %s needs %.2f liters of fuel.%n",v.getName(),fuel);
			total_fuel +=fuel;
		}
		output.printf("Total fuel needs is %.2f liters%n",total_fuel);
	}
}
