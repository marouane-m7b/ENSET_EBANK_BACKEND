package net.mahboub.enset_ebank_backend.services;

import net.mahboub.enset_ebank_backend.entities.BankAccount;
import net.mahboub.enset_ebank_backend.entities.CurrentAccount;
import net.mahboub.enset_ebank_backend.entities.Customer;
import net.mahboub.enset_ebank_backend.entities.SavingAccount;

import java.util.List;

public interface BankAccountService {
    Customer saveCustomer(Customer customer);
    CurrentAccount saveCurrentBankAccount(double initialBalance, double overDraft, Long customerId);
    SavingAccount saveSavingBankAccount(double initialBalance, double interestRate, Long customerId);
    List<Customer> listCustomers();
    BankAccount getBankAccount(String accountId);
    void debit(String accountId, double amount, String description);
    void credit(String accountId, double amount, String description);
    void transfer(String accountIdSource, String accountIdDestination, double amount);
    List<BankAccount> bankAccountList();
}