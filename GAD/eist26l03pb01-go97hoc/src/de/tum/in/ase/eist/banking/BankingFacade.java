package de.tum.in.ase.eist.banking;

//TODO 1 Implement all the public methods from the classes TransactionController and BankAccountController

import de.tum.in.ase.eist.Client;

public class BankingFacade {
    private BankAccountController bankAccountController;
    private TransactionController transactionController;



    public BankingFacade() {
        this.transactionController = new TransactionController();
        this.bankAccountController = new BankAccountController();}

    public void withdrawCash(Client client, String pinCode, double amount) {
        if (!bankAccountController.authenticate(client, pinCode)) {
            System.out.println("Incorrect PIN Code. Access denied.");}
        else {transactionController.withdrawCash(client, amount);
        }
    }

    public void depositCash(Client client, String pinCode, double amount) {
        if (!bankAccountController.authenticate(client, pinCode)) {
            System.out.println("Incorrect PIN Code. Access denied.");}
            else{
                transactionController.depositCash(client, amount);
            }
        }

    public void openBankAccount(Client client) {
        bankAccountController.openBankAccount(client);
    }
}
