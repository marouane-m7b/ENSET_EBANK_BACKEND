package net.mahboub.enset_ebank_backend;

import net.mahboub.enset_ebank_backend.entities.AccountOperation;
import net.mahboub.enset_ebank_backend.entities.CurrentAccount;
import net.mahboub.enset_ebank_backend.entities.Customer;
import net.mahboub.enset_ebank_backend.entities.SavingAccount;
import net.mahboub.enset_ebank_backend.enums.AccountStatus;
import net.mahboub.enset_ebank_backend.enums.OperationType;
import net.mahboub.enset_ebank_backend.repositories.AccountOperationRepository;
import net.mahboub.enset_ebank_backend.repositories.BankAccountRepository;
import net.mahboub.enset_ebank_backend.repositories.CustomerRepository;
import net.mahboub.enset_ebank_backend.services.BankService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.UUID;
import java.util.stream.Stream;

@SpringBootApplication
public class EnsetEbankBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(EnsetEbankBackendApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(BankService bankService) {
        return args -> {
            bankService.consulter();
        };
    }

    //@Bean
    CommandLineRunner start(CustomerRepository customerRepository,
                            BankAccountRepository bankAccountRepository,
                            AccountOperationRepository accountOperationRepository){
        return args -> {
            Stream.of("Hassan","Yassine","Aicha").forEach(name->{
                Customer customer=new Customer();
                customer.setName(name);
                customer.setEmail(name+"@gmail.com");
                customerRepository.save(customer);
            });
            customerRepository.findAll().forEach(cust->{
                CurrentAccount currentAccount=new CurrentAccount();
                currentAccount.setId(UUID.randomUUID().toString());
                currentAccount.setBalance(Math.random()*90000);
                currentAccount.setCreatedAt(new Date());
                currentAccount.setStatus(AccountStatus.CREATED);
                currentAccount.setCustomer(cust);
                currentAccount.setOverDraft(9000);
                bankAccountRepository.save(currentAccount);

                SavingAccount savingAccount=new SavingAccount();
                savingAccount.setId(UUID.randomUUID().toString());
                savingAccount.setBalance(Math.random()*90000);
                savingAccount.setCreatedAt(new Date());
                savingAccount.setStatus(AccountStatus.CREATED);
                savingAccount.setCustomer(cust);
                savingAccount.setInterestRate(5.5);
                bankAccountRepository.save(savingAccount);

            });
            bankAccountRepository.findAll().forEach(acc->{
                for (int i = 0; i <10 ; i++) {
                    AccountOperation accountOperation=new AccountOperation();
                    accountOperation.setOperationDate(new Date());
                    accountOperation.setAmount(Math.random()*12000);
                    accountOperation.setType(Math.random()>0.5? OperationType.DEBIT: OperationType.CREDIT);
                    accountOperation.setBankAccount(acc);
                    accountOperationRepository.save(accountOperation);
                }

            });
        };

    }


}
