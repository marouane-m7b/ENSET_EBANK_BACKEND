package net.mahboub.enset_ebank_backend.dtos;

import lombok.Data;
import net.mahboub.enset_ebank_backend.enums.AccountStatus;

import java.util.Date;

@Data
public class SavingBankAccountDTO extends BankAccountDTO {
    private String id;
    private double balance;
    private Date createdAt;
    private AccountStatus status;
    private CustomerDTO customerDTO;
    private double interestRate;
}