package chapter09.shipping;

public class Company {
	private static Company instance = new Company();
	private String name;
	private Vehicle[] fleet;
	private int v_num=0;

	public static Company getCompany(){
		return instance;
	}

	private Company(){
		fleet = new Vehicle[10];
	}

	public void addVehicle(Vehicle v){
		fleet[v_num++]=v;
	}

	public Vehicle getVehicle(int cust_index){
		return fleet[cust_index];
	}

	public int getFleetSize(){
		return v_num;
	}
}