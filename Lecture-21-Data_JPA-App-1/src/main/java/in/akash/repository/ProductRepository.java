package in.akash.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.akash.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer>{

}
