package net.mahboub.enset_ebank_backend.services;

import net.mahboub.enset_ebank_backend.entities.BankAccount;
import net.mahboub.enset_ebank_backend.entities.CurrentAccount;
import net.mahboub.enset_ebank_backend.entities.Customer;
import net.mahboub.enset_ebank_backend.entities.SavingAccount;

import java.util.List;

public class BankAccountServiceImpl implements BankAccountService {
    @Override
    public Customer saveCustomer(Customer customer) {
        return null;
    }

    @Override
    public CurrentAccount saveCurrentBankAccount(double initialBalance, double overDraft, Long customerId) {
        return null;
    }

    @Override
    public SavingAccount saveSavingBankAccount(double initialBalance, double interestRate, Long customerId) {
        return null;
    }

    @Override
    public List<Customer> listCustomers() {
        return List.of();
    }

    @Override
    public BankAccount getBankAccount(String accountId) {
        return null;
    }

    @Override
    public void debit(String accountId, double amount, String description) {

    }

    @Override
    public void credit(String accountId, double amount, String description) {

    }

    @Override
    public void transfer(String accountIdSource, String accountIdDestination, double amount) {

    }

    @Override
    public List<BankAccount> bankAccountList() {
        return List.of();
    }
}
