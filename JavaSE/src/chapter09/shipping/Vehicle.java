package chapter09.shipping;

public abstract class Vehicle{

	public abstract double calcTripDistance();
	public abstract double calcFuelEfficency();
//    Template Method Design Pattern
    public final double caldFuelNeeds(){
        return calcTripDistance() / calcFuelEfficency();
    }
	public abstract String getName();

}
