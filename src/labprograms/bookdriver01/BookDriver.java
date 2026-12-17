package labprograms;

class Book{

    //    instance variables
    int bookId;
    String bookName;
    String author;
    double price;

//    1.Default Constructor

    Book() {
        bookId = 101;
        bookName = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

//    parameterized Constructor (4 parameters)

    Book(int bookId, String bookName, String author, double price) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
    }

    //    3.overloaded constructor
    Book(int bookId, String bookName){
        this.bookId=bookId;
        this.bookName=bookName;
        this.author= "Not Assigned";
        this.price=0.0;
    }

    //    4.overloaded constructor(3 parameters)
    Book(int bookId, String bookName,String author){
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price=0.0;
    }

    void display(){
        System.out.println("Book Id:"+bookId);
        System.out.println("Book name:"+bookName);
        System.out.println("Author:"+author);
        System.out.println("Price:"+price);
        System.out.println("------------------------------");
    }
}

public class BookDriver {
    public static void main(String[] args) {
        Book b1=new Book();
        Book b2=new Book(102, "Java Programming","James Gosling",650);
        Book b3=new Book(105, "Python Programming");
        Book b4=new Book(104, "Effective Java","Joshu Bloch",900);

        b1.display();
        b2.display();
        b3.display();
        b4.display();
    }
}
