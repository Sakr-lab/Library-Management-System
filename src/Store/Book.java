package Store;

public class Book {
    private int id;
    private String title;
    private String author;
    private String genre;
    private int publicationYear;
    private int copiesAvailable;

    //Constructor
    public Book(int id,String title,String author,String genre,int publicationYear,int copiesAvailable){
        this.id=id;
        this.title=title;
        this.author=author;
        this.genre=genre;
        this.publicationYear=publicationYear;
        this.copiesAvailable=copiesAvailable;
    }

    //Getters
    public int getId() {return id;}
    public String getAuthor() {return author;}
    public String getTitle() {return title;}
    public String getGenre() {return genre;}
    public int getPublicationYear() {return publicationYear;}
    public int getCopiesAvailable() {return copiesAvailable;}

    //Setters
    public void setCopiesAvailable(int copies){this.copiesAvailable=copies;}

    //Display method
    public void displayBook() {
        System.out.println(id+": "+title+" by "+author+" ("+genre+", "+publicationYear+") - Copies: "+copiesAvailable);
    }
}
