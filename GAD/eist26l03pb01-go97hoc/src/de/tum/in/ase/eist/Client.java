package de.tum.in.ase.eist;

import de.tum.in.ase.eist.banking.BankAccountController;
import de.tum.in.ase.eist.banking.BankingFacade;
import de.tum.in.ase.eist.banking.TransactionController;

public class Client {

    // TODO 2 remove all associations to the different controllers in class Client use the facade instead.
    private final String cardHolder;
    private String cardNumber;
    private String pinCode;
    private double balance;



private BankingFacade bankingFacade;
    public Client(String cardHolder, double initialBalance) {
        this.cardHolder = cardHolder;
        this.balance = initialBalance;
      this.bankingFacade=new BankingFacade();
    }



    public void depositCash(String pinCode, double cash) {
        bankingFacade.depositCash(this,pinCode,cash);}




    public void withdrawCash(String pinCode, double cash) {
        bankingFacade.withdrawCash(this,pinCode,cash);}


    public void openBankAccount() {
        bankingFacade.openBankAccount(this);
    }

    public String getCardHolder() {
        return cardHolder;
    }

    public String getCardNumber() {
        return this.cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public double getBalance() {
        return this.balance;
    }

    public void setBalance(double initialBalance) {
        this.balance = initialBalance;
    }

    public String getPinCode() {
        return this.pinCode;
    }

    public final void setPinCode(String pinCode) {
        this.pinCode = pinCode;
    }
}

