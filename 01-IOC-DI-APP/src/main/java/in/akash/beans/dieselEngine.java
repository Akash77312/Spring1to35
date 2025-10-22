package in.akash.beans;

public class dieselEngine implements IEngine{

	public dieselEngine() {
		System.out.println("Diesel Engine :: constructor");
	}
	
	@Override
	public int start() {
		System.out.println("Diesel Engine Started...");
		return 1;
	}
	
		
}
