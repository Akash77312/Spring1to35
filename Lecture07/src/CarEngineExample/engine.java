package CarEngineExample;

public class engine {

	public void drive() {
		
		car c= new car();
		
		int start = c.start();
		
		if(start>=1) {
			System.out.println("Engine! Started...");
		}
	}
}
