package chapter09.shipping;

public class Truck extends Vehicle{
	private String capa;

	public Truck(double max_load){
		String capa = max_load+"kg";
	}

	public double calcTripDistance(){
	return 100.0;
	}
	
	public double calcFuelEfficency(){
	return 8.1;
	}

	public String getName(){
		return "Truck";
	}
}
