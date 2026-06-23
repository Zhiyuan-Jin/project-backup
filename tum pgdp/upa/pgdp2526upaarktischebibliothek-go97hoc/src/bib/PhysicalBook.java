package bib;

public class PhysicalBook extends Book {
    private String shelf;
    //TODO: Implement the constructor.

    public PhysicalBook(String title, String author, String shelf) {
       super(title, author);
        this.shelf = shelf;
    }

    //TODO: Implement the methods.


    public String getShelf() {
        return shelf;
    }

    public void setShelf(String shelf) {
        this.shelf = shelf;
    }

    public String displayName() {
        return super.displayName() + " (PhysicalBook)";
    }

    @Override
    public boolean canLoanOut(String person) {
        return true;
    }

    @Override
    public boolean loanOut(String person) {
        return canLoanOut(person);
    }
}
