package in.akash.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import in.akash.entity.Student;
import jakarta.transaction.Transactional;

public interface StudentRepository extends JpaRepository<Student, Integer>{
	
//	***************************************************************JPA********************


	
	
	
	
	
	
	
	
	
//	***************************************************************
////custom query
//	@Modifying
//	@Transactional
//	@Query("delete from Student s where s.id = :sid")
//	void deleteStudent(Integer sid);
//
//	@Modifying
//	@Transactional
//	@Query("update Student set gender= :gender where id=:sid")
//	void updateStudentGender(Integer sid, String gender);
//	
//	@Modifying
//	@Transactional
//	@Query("INSERT INTO Student(id,gender,name,rank) VALUES(:id,:gender,:name,:rank)")
//	void insertStudentData(int id,String gender,String name,long rank);
//	
//
//	
//
//	@Query("from Student")
//	public void selectStudents();
	
	
	
//	***************************************************************CRUD********************
//	public List<Student> findByGender(String Gender);
//	
//	public List<Student> findByRankGreaterThanEqual(long rank);
//	
//	public List<Student> findByRankLessThanEqual(long rank);
//	
//	public List<Student> findByRankLessThanEqualAndGender(long rank,String gender);
	
	
//	Custom Query
//	@Query(value="select * from student_dtls", nativeQuery = true)
//    List<Student> getAllStudents();
//
//    @Query("from Student")
//    List<Student> getStudents();

}
