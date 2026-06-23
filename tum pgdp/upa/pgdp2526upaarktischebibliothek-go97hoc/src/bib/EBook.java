package bib;

public class EBook extends Book {
    private LoanRegistry loanRegistry;
    private int remainingLoans;
    private int allowedLoans;
    //TODO: Implement the constructor.

    public EBook(String title, String author, int allowedLoans) {
        super(title, author);
        this.allowedLoans = allowedLoans;
    }

    //TODO: Implement the methods.


    @Override
    public String displayName() {
        return super.displayName() + " (E-Book)";
    }
}
