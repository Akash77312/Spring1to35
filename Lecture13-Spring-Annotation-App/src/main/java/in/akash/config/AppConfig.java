package in.akash.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import in.akash.Robot;

@Configuration
@ComponentScan(basePackages = {"in.akash"})
public class AppConfig {
	public AppConfig() {
		System.out.println("AppConfig:: Constructor");
	}
	
	@Bean
	public Robot bulidRobot() {
		Robot r = new Robot();
		return r;
		
	}
}
