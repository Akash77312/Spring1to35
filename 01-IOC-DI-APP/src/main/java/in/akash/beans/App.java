package in.akash.beans;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
	public static void main(String[] args) {
		// starting iOC container
		ApplicationContext context = new ClassPathXmlApplicationContext("Beans.xml");
		
		// getting bean object from IOC
		Car car = context.getBean(Car.class);
		car.drive();
	}

}
