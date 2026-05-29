public class Book
{
    // Stores the title of the book
    private String title;

    // Stores the author's name
    private String author;

    // Keeps track of whether the book can be checked out
    private boolean isAvailable;

    // Stores the image link for the book cover
    private String coverURL;


    // Constructor
    // Runs when a new Book object is created
    public Book(String title, String author, boolean isAvailable, String coverURL){

        // "this" refers to the current object's variables
        this.title = title;
        this.author = author;
        this.isAvailable = isAvailable;
        this.coverURL = coverURL;
    }


    // Getter method
    // Returns the book title
    public String getTitle(){
        return title;
    }


    // Returns the author's name
    public String getAuthor(){
        return author;
    }


    // Returns true or false depending on availability
    public boolean isAvailable(){
        return isAvailable;
    }


    // Returns the image URL for the cover
    public String getCoverURL(){
        return coverURL;
    }


    // Setter method
    // Changes the availability status of the book
    public void setAvailable(boolean available){

        // Updates the isAvailable variable
        this.isAvailable = available;
    }
}