package in.akash.main;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.ClassPathResource;

import in.akash.Car;

public class Main {
	public static void main(String[] args) {
		
//		Lazy Loading
		
		BeanFactory factory =new XmlBeanFactory(new ClassPathResource ("Beans.xml"));
//		Car car = factory.getBean(Car.class);
		
		
//		eager loading
		System.out.println("ApplicationContext Started..");
		ApplicationContext context = new ClassPathXmlApplicationContext("Beans.xml");
		Car bean = context.getBean(Car.class);
		bean.drive();
	}
}

