package in.akash.beans;

public class petrolEngine implements IEngine{

	public petrolEngine() {
		System.out.println("Petrol Engine :: constructor");
	}
	
	@Override
	public int start() {
		System.out.println("Petrol Engine Started...");
		return 1;
	}

}
