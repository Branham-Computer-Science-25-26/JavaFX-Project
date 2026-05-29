import javafx.fxml.FXML;
import javafx.scene.control.*; // Imports JavaFX UI controls like TextField and Label
import javafx.scene.image.Image; // Used to store image data
import javafx.scene.image.ImageView; // Used to display images on the screen

import java.util.ArrayList;

public class LibraryController {

    // Connects JavaFX UI components from the FXML file to this class
    @FXML private TextField searchField;
    @FXML private Label statusLabel;
    @FXML private ImageView coverImageView;

    // ArrayList used to store all books in the library
    public ArrayList<Book> library = new ArrayList<>();


    // Runs automatically when the program starts
    // Adds sample books into the library
    public void initialize() {

        library.add(new Book(
                "The Great Gatsby",
                "F. Scott Fitzgerald",
                true,
                "https://covers.openlibrary.org/b/id/7222246-L.jpg"
        ));

        library.add(new Book(
                "1984",
                "George Orwell",
                false,
                "https://covers.openlibrary.org/b/id/153541-L.jpg"
        ));
    }


    // Called when the Search button is pressed
    @FXML
    public void searchBook() {

        // Gets the text typed by the user
        String searchText = searchField.getText();

        // Prevents errors if the text field is empty
        if (searchText == null) {
            searchText = "";
        }

        // Converts text to lowercase for easier searching
        searchText = searchText.toLowerCase();

        // Loops through every book in the library
        for (Book book : library) {

            // Checks if the title contains the search text
            if (book.getTitle().toLowerCase().contains(searchText)) {

                // Displays the book information
                statusLabel.setText(
                        "Title: " + book.getTitle()
                                + "\nAuthor: " + book.getAuthor()
                                + "\nAvailable: " + book.isAvailable()
                );

                // Loads and displays the book cover image
                Image cover = new Image(book.getCoverURL());
                coverImageView.setImage(cover);

                // Stops the method once a matching book is found
                return;
            }
        }

        // Runs if no matching book was found
        statusLabel.setText("Book not found.");
        coverImageView.setImage(null);
    }


    // Called when the Checkout button is pressed
    @FXML
    public void checkoutBook() {

        // Gets the user input
        String searchText = searchField.getText();

        // Prevents null errors
        if (searchText == null) {
            searchText = "";
        }

        // Makes searching case-insensitive
        searchText = searchText.toLowerCase();

        // Searches through all books
        for (Book book : library) {

            // Finds a matching title
            if (book.getTitle().toLowerCase().contains(searchText)) {

                // Checks if the book is available
                if (book.isAvailable()) {

                    // Marks the book as checked out
                    book.setAvailable(false);

                    // Updates the status message
                    statusLabel.setText("You checked out: " + book.getTitle());

                } else {

                    // Runs if the book is already checked out
                    statusLabel.setText("Book is already checked out.");
                }

                // Ends the method after finding the book
                return;
            }
        }

        // Runs if the book was not found
        statusLabel.setText("Book not found.");
    }
   /*
    @param = The name of the book desired
    @return = The image of the book and choice where or not the user wants to check out the book or see if it is available
*/
    // Called when the Return button is pressed
    @FXML
    public void returnBook() {

        // Gets the user input
        String searchText = searchField.getText();

        // Prevents null errors
        if (searchText == null) {
            searchText = "";
        }

        // Converts text to lowercase
        searchText = searchText.toLowerCase();

        // Searches through all books
        for (Book book : library) {

            // Finds the matching book title
            if (book.getTitle().toLowerCase().contains(searchText)) {

                // Marks the book as available again
                book.setAvailable(true);

                // Updates the status message
                statusLabel.setText("Returned: " + book.getTitle());

                // Stops the method after returning the book
                return;
            }
        }

        // Runs if the book was not found
        statusLabel.setText("Book not found.");
    }
}