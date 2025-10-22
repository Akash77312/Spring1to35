package in.akash;

import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.akash.entity.Account;
import in.akash.entity.AccountPK;
import in.akash.repository.AccountRepository;

@SpringBootApplication
public class Application {

    private final AccountRepository accountRepository;

    Application(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
		
		AccountRepository accRepo = context.getBean(AccountRepository.class);
//		Insertion
		/*
		AccountPK pk = new AccountPK();
		pk.setAccId(2);
		pk.setAccNum(9618865l);
		pk.setAccType("Saving");
		
		Account acc = new Account();
		acc.setBranch("BTM");
		acc.setHolderName("Akash");
		acc.setAccountPk(pk);
		
		accRepo.save(acc);
		
		System.out.println("inserted");
		*/
		
		
//		Retrival
		
		AccountPK pk = new AccountPK();
		pk.setAccId(2);
		pk.setAccNum(9618865l);
		pk.setAccType("Saving");
		
		Optional<Account> findbyId = accRepo.findById(pk);
		System.out.println(findbyId.get());
		
		
	}

}
