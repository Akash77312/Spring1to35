package in.akash.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.akash.entity.Address;

public interface AddressRepository extends JpaRepository<Address, Integer>{

}
