package in.akash;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import in.akash.entity.Product;
import in.akash.entity.Student;
import in.akash.repository.ProductRepository;
import in.akash.repository.ProductRepository;
import in.akash.repository.StudentRepository;

@SpringBootApplication
public class Lecture21DataJpaApp1Application {
    private final ProductRepository productRepository;

    Lecture21DataJpaApp1Application(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }


	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Lecture21DataJpaApp1Application.class, args);
		StudentRepository studentRepo = context.getBean(StudentRepository.class);
		
//		Product
		ProductRepository studentPro = context.getBean(ProductRepository.class);
		
		Product p = new Product();
		p.setProductName("keyword");
		p.setProductPrice(100.10);
		studentPro.save(p);
		System.out.println("Inserted");
		
		
		
//		ACTIVESW
////		
//		Student student  = studentRepo.findById(101).get();
//		
//		student.setActiveSW("N");
//		studentRepo.save(student);
//		
//		
		
		
//		TimeStamping
		
//		Student s = new Student(101,"Akash","Male",1111, "Y");
//		studentRepo.save(s);
//		System.out.println("Inserted..");
//		
	
		
		
		
		
//*************************System.out.println("Deleted..");******JPA********************
//		Custom query 
//		studentRepo.deleteStudent(106);
//		System.out.println("Deleted..");
		
//		studentRepo.updateStudentGender(105, "Male");
//		System.out.println("Updated..");
		
//		studentRepo.insertStudentData(106, "Femal", "Pihu", 1001);
//		System.out.println("Inserted..");
		
		
//		studentRepo.selectStudents();
		
		
		
		
//		List<Student> students = studentRepo.findAll();
//		students.forEach(System.out::println);
//		----------
//		Scanner sc = new Scanner(System.in);
//		System.out.print("Enter Page no : ");
//		int pageno = sc.nextInt();
//		int pagesize = 3;
//		
//		PageRequest pageReq = PageRequest.of(pageno-1, pagesize);
//		Page<Student> page = studentRepo.findAll(pageReq);
//		List<Student> students = page.getContent();
//		students.forEach(System.out::println);
//		======Sorting=====
		
//		List<Student> students = studentRepo.findAll(Sort.by("name"));
//		List<Student> students = studentRepo.findAll(Sort.by("name").descending());
//		students.forEach(System.out::println);
		//*******************************Sorting and Pagging********************		
		
//		Here two condition are added
		
//		Student s = new Student();
//		s.setGender("Male");//1 condition
//		s.setRank(10000);//2 condition
		
//		Example<Student> example = Example.of(s);
//		
//		List<Student> students = studentRepo.findAll(example);
//		students.forEach(System.out::println);
		
		
		
		
		
//*******************************CRUD********************
//		List<Student> maleStudent = studentRepo.findByGender("Male");
//		maleStudent.forEach(System.out::println);
		
//		List<Student> rankStudent = studentRepo.findByRankGreaterThanEqual(200);
//		rankStudent.forEach(System.out::println);
		
//		List<Student> rankStudent = studentRepo.findByRankLessThanEqual(200);
		
//		List<Student> rankGenderStudent = studentRepo.findByRankLessThanEqualAndGender(1000,"Female");
//		rankGenderStudent.forEach(System.out::println);
		
		
//		Custom Query
//		List<Student>students =  studentRepo.getAllStudents();
//		List<Student>students =  studentRepo.getStudents();
//		students.forEach(System.out::println);
		
	}

}
