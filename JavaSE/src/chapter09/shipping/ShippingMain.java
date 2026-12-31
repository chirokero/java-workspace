package chapter09.shipping;

import java.io.*;

public class ShippingMain{
	public static void main(String[] args) {
		
		Company c = Company.getCompany();

		c.addVehicle( new Truck(10000.0));
		c.addVehicle( new Truck(15000.0));
		c.addVehicle( new Trailer(500000.0));
		c.addVehicle( new Truck(9500.0));
		c.addVehicle( new Trailer(750000.0));

		FuelNeedsReport report = new FuelNeedsReport();
		report.generateText(System.out);
	}
}
