package in.akash.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.akash.entity.Account;
import in.akash.entity.AccountPK;

public interface AccountRepository extends JpaRepository<Account, AccountPK>{

}
