package net.mahboub.enset_ebank_backend.repositories;

import net.mahboub.enset_ebank_backend.entities.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankAccountRepository extends JpaRepository<BankAccount,String> {
}
