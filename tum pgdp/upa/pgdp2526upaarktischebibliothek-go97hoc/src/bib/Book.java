package bib;

public abstract class Book {
    private String title;
    private String author;

    //TODO: Implement the constructor.
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }



    //TODO: Implement the methods.
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String displayName()  {
        return title + " by " + author;
    }

   public boolean canLoanOut(String person){
        return true;
   }

    public boolean loanOut(String person){
        return true;
    }
}
