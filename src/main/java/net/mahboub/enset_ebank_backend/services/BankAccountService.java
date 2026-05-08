package net.mahboub.enset_ebank_backend.services;

import net.mahboub.enset_ebank_backend.entities.BankAccount;
import net.mahboub.enset_ebank_backend.entities.CurrentAccount;
import net.mahboub.enset_ebank_backend.entities.Customer;
import net.mahboub.enset_ebank_backend.entities.SavingAccount;
import net.mahboub.enset_ebank_backend.exceptions.BalanceNotSufficientException;
import net.mahboub.enset_ebank_backend.exceptions.BankAccountNotFoundException;

import java.util.List;

public interface BankAccountService {
    Customer saveCustomer(Customer customer);
    CurrentAccount saveCurrentBankAccount(double initialBalance, double overDraft, Long customerId);
    SavingAccount saveSavingBankAccount(double initialBalance, double interestRate, Long customerId);
    List<Customer> listCustomers();
    BankAccount getBankAccount(String accountId) throws BankAccountNotFoundException;
    void debit(String accountId, double amount, String description) throws BalanceNotSufficientException, BankAccountNotFoundException;
    void credit(String accountId, double amount, String description) throws BankAccountNotFoundException;
    void transfer(String accountIdSource, String accountIdDestination, double amount) throws BalanceNotSufficientException, BankAccountNotFoundException;
    List<BankAccount> bankAccountList();
}