package de.tum.in.ase.eist.Model;

import java.util.LinkedList;

// Sequential log of all Transactions
// Must implement the following methods:
// - insertTransaction(Transaction transaction): boolean
// - begin(): Transaction
// - next(Transaction transaction): Transaction
//
// DO NOT CHANGE THE EXISTING METHOD SIGNATURES
// Add any fields you like
// You may add private helper methods
public class TransactionLog {
    // Add fields here
    LinkedList<Transaction> transactions;
    //
    // Constructor
    // TODO L03P02 Model 1.1:Implement the Constructor in TransactionLog

    public TransactionLog() {
        transactions = new LinkedList<>();
    }

    // Append a Transaction to the TransactionLog
    // Returns true when succesful
    // TODO L03P02 Model 1.2: Implement the insertTransaction method in TransactionLog
    public boolean insertTransaction(Transaction transaction) {
        if (transactions.add(transaction)) {
            return true;
        } else
            return false;
    }

    // Returns the first Transaction in the TransactionLog
    // TODO L03P02 Model 1.3: Implement the begin method in TransactionLog
    public Transaction begin() {
        if (transactions == null) {
            return null;
        } else {
            return transactions.getFirst();
        }
    }

    // Given a Transaction, returns the next Transaction in the TransactionLog
    // Returns null if the given Transaction is not in the TransactionLog
    // Returns null if there is no succeeding Transaction
    // TODO L03P02 Model 1.4: Implement the next method in TransactionLog

    public Transaction next(Transaction transaction) {
        if (!transactions.contains(transaction)) return null;
        if (transactions.getLast() == transaction) {
            return null;
        }
        int j=0;
        for (int i = 0; i < transactions.size(); i++) {
            if (transactions.get(i) == transaction) {
                j=i+1;
            }
        }
        return transactions.get(j);}
    }


