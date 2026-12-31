package chapter09.shipping;

public class Trailer extends Vehicle{

	private String capa;

	public Trailer(double max_load){
		String capa = max_load+"kg";
	}
	
	public double calcTripDistance(){
	return 50.0;
	}
	
	public double calcFuelEfficency(){
	return 5.2;
	}

	public String getName(){
		return "Trailer";
	}
}
