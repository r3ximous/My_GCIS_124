package main.java.Activity1;

public class BOOK {
    
    private String title;
    private String author;
    private int num_books;
    private BookStatus status;

    public BOOK(String title, String author, int num_books, BookStatus status) 
    {
        this.title = title;
        this.author = author;
        this.num_books = num_books;
        this.status = status;
    }

    public BOOK(String title, String author) 
    {
        this.title = title;
        this.author = author;
        this.num_books = 1;
        this.status = BookStatus.AVAILABLE;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getNum_books() {
        return num_books;
    }

    public BookStatus getStatus() {
        return status;
    }

    /*
    * This method is used to check the availability of the book
    * @return boolean
    */
    public BookStatus Availibilty_Status(){
        if (this.num_books > 0)
        {
            return BookStatus.AVAILABLE;
        }
        else
        {
            return BookStatus.CHECKED_OUT;
        }
    }

    /*
     * This method is used to check out a book
     * @return boolean
     */
    public boolean check_out(){
        if (this.num_books > 0)
        {
            this.num_books -= 1;
            return true;
        }
        else
        {
            return false;
        }
    }

    public String equals(BOOK book) {
        if (this.title.equals(book.title) && this.author.equals(book.author))
        {
            return "The books are the same";
        }
        else
        {
            return "The books are different";
        }
    }

    /*
     * This method is used to display a string that represents information about the book
     * @return String
     */
    public String toString() 
    {
        String base = "The book " + this.title + " by " + this.author ;
        
        if (this.status == BookStatus.AVAILABLE)
        {
            base += " has " + this.num_books + " copies available";
        }
        else
        {
            base += " has no copies available";
        }

        return base;
    }

}
