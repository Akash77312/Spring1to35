package in.akash;

import in.akash.entity.Passport;
import in.akash.entity.Person;
import in.akash.repository.PassportRepo;
import in.akash.repository.PersonRepo;

import java.time.LocalDate;
import java.util.Date;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
		
		PersonRepo personRepo = context.getBean(PersonRepo.class);
		PassportRepo passportRepo = context.getBean(PassportRepo.class);
		
		Person per = new Person();
		per.setPersonName("Akash");
		per.setPersonGender("Male");
		
		Passport pas = new Passport();
		pas.setPersonNum("kGF54515DD");
		pas.setIssuedDate(LocalDate.now());
		pas.setExpiryDate(LocalDate.now().plusYears(10));
		
		per.setPassport(pas);
		pas.setPerson(per);
		
//		personRepo.save(per);
		
//		personRepo.findById(1);
		
		personRepo.deleteById(1);
		
		
		
	}

}
