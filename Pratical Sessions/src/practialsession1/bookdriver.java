package lab_programs.book_driver01;
class book{
    //instance variables
    int bookid;
    String bookname;
    String author;
    double price;

    //1.default constructor
    book(){
        bookid=101;
        bookname="unknow";
        author="unknow";
        price = 0.0;

    }
    //2.parameterized constructor
    book(int bookid,String bookname, String author, double price){
        this.bookid=bookid;
        this.bookname=bookname;
        this.author=author;
        this.price=price;
    }

    //3. overloaded constructor(2 parameters)
    book(int bookid,String bookname){
        this.bookid=bookid;
        this.bookname=bookname;
        this.author="not assigned";
        this.price=0.0;}

    //4.overloaded constructor (3 parameters)
    book(int bookid,String bookname, String author){
        this.bookid=bookid;
        this.bookname=bookname;
        this.author=author;
        this.price=0.0;
    }

    //display method
    void display(){
        System.out.println("book id   : "+ bookid);
        System.out.println("book name   : "+ bookname);
        System.out.println("author  : "+ author);
        System.out.println("price   : "+ price);
        System.out.println("----------------------------");
    }



}

public class bookdriver {
    public static void main(String[] args) {
        //1.calling default constructor
        book b1 = new book();

        //2.calling parameterized constructor
        book b2 = new book(102,"java programming","james gosling",650.0);

        //3.calling overloaded constructor
        book b3 = new book(103,"python programming");

        //4.calling overloaded constructor
        book b4 = new book(104,"effective java","joshua bloch");

        //display all object
        b1.display();
        b2.display();
        b3.display();
        b4.display();

    }
}