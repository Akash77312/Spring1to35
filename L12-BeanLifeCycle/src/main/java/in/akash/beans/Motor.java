package in.akash.beans;
import javax.annotation.*;
public class Motor {
	
	public Motor(){
		System.out.println("Motor :: Constructor");
	}
//	public void start() {
//		System.out.println("Motor Started...");
//	}
//	
//	public void doWork() {
//		System.out.println("Motor Pulling Water...");
//	}
//	
//	public void stop() {
//		System.out.println("Motor Stopped...");
//	}
	
////	Programmatically Approach
///import org.springframework.beans.factory.DisposableBean;
//import org.springframework.beans.factory.InitializingBean;
//
//public class Motor implements InitializingBean,DisposableBean {
//	public void afterPropertiesSet() throws Exception {
//		System.out.println("Motor Started...");
//	}
//	
//	public void doWork() {
//		System.out.println("Motor Pulling Water...");
//	}
//	
//	public void destroy() throws Exception{
//		System.out.println("Motor Stopped...");
//	}
	
//	Annotation Approach
//	@PostConstruct
//	public void m1() throws Exception {
//		System.out.println("Motor Started...");
//	}
//	
//	public void doWork() {
//		System.out.println("Motor Pulling Water...");
//	}
//	@PreDestroy
//	public void m2() throws Exception{
//		System.out.println("Motor Stopped...");
//	}
	
}
