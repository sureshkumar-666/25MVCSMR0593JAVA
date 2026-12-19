package labprograms;

class Book{

    int bookId;
    String bookname;
    String author;
    double price;

    Book(){
        bookId = 101;
        bookname= "unknown";
        author = "unknown";
        price = 0.0;

    }

    Book(int bookId, String bookName, String author, double price){
        this.bookId=bookId;
        this.bookname= bookName;
        this.author= author;
        this.price= price;
    }

    Book(int bookId, String bookName){
        this.bookId=bookId;
        this.bookname= bookName;
        this.author= "Not Assigned";
        this.price= 0.0;
    }

    Book(int bookId, String bookName, String author){
        this.bookId = bookId;
        this.bookname = bookName;
        this.author = "author";
        this.price = 0.0;
    }

    void display() {
        System.out.println("Book ID :" + bookId);
        System.out.println("Book Name :" + bookname);
        System.out.println("Author :" + author);
        System.out.println("Price :" + price);
        System.out.println("----------------------");
    }


}

public class Bookdriver01{
    public static void main(String[] args) {
        Book b1 = new Book();

        Book b2 = new Book(102, "Java programming", "James Gosling", 650.50);

        Book b3 = new Book(103, "Python Programming");

        Book b4 = new Book(104, "effective java", "Joshua block");


        b1.display();
        b2.display();
        b3.display();
        b4.display();
    }
}
