package in.akash.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.akash.entity.User;

public interface UserRepo extends JpaRepository<User, Integer>{

}
