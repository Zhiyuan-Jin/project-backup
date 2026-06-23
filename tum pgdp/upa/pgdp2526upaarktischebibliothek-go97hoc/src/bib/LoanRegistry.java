package bib;

import java.util.Set;

/**
 * Don't change this class. You can use these methods for your implementation.
 */
public class LoanRegistry {
    Set<String> people;

    public LoanRegistry() {
        people = new java.util.HashSet<>();
    }

    public void registerLoan(String person) {
        people.add(person);
    }

    public void registerReturn(String person) {
        people.remove(person);
    }


    public boolean isLoanedTo(String person) {
        return people.contains(person);
    }
}
