package LooselyCarEngineExample;

import java.lang.reflect.Field;

public class Main {
	
//	if you using this then unComment Costrucor in Car Class
	
//	public static void main(String[] args) {
//		
//		Car car = new Car(new PetrolEngine());
//		car.drive();
//		
//	}
	
	
//	Loosely Coupling
	public static void main(String[] args) throws Exception{
//		Field Injection
		Class<?> clz = Class.forName("LooselyCarEngineExample.Car");
		
		Object obj = clz.newInstance();
		
		Car carObj = (Car)obj;
		
		Field engField = clz.getDeclaredField("eng");
		
		engField.setAccessible(true);
		
//		Injecting Value to Variable
		
		engField.set(carObj, new PetrolEngine());
		
		carObj.drive();
		
	}
}