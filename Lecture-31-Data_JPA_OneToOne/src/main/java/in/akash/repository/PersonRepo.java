package in.akash.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.akash.entity.Person;

public interface PersonRepo extends JpaRepository<Person, Integer>{

}
