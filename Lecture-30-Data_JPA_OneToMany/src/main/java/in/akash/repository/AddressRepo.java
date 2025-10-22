package in.akash.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.akash.entity.Address;

public interface AddressRepo extends JpaRepository<Address, Integer>{

}
