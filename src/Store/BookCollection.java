package Store;

import java.util.ArrayList;

public class BookCollection {
    private ArrayList<Book> books;

    public BookCollection(){
        books=new ArrayList<>();
    }

    public void addBook(Book b){
        books.add(b);
    }

    public void removeBook(int id){
        books.removeIf(book ->book.getId()==id);
    }

    public void displayAllBooks(){
        for(Book b:books) b.displayBook();
    }

    public void searchByTitle(String title){
        for(Book b:books){
            if(b.getTitle().equalsIgnoreCase(title))b.displayBook();
        }
    }

    public void searchByAuthor(String author){
        for(Book b:books){
            if(b.getAuthor().equalsIgnoreCase(author))b.displayBook();
        }
    }

    public void searchByGenre(String genre){
        for(Book b:books){
            if(b.getGenre().equalsIgnoreCase(genre))b.displayBook();
        }
    }

    public void searchByYear(int year){
        for(Book b:books){
            if(b.getPublicationYear()==year) b.displayBook();
        }
    }
}
