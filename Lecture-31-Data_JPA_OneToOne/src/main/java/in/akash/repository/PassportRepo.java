package in.akash.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.akash.entity.Person;

public interface PassportRepo extends JpaRepository<Person, Integer>{

}
