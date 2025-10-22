package LooselyCarEngineExample;

public class DesielEngine implements IEngine{
	@Override
	public int start() {
		System.out.println("Diesel Engine Start...");
		return 1;
	}
}
