package LAB04;

import java.awt.print.Book;

public class LibraryBook {
    String Title;
    int Price;

    LibraryBook(){        // default Constructor
        Title = "Unknown";
        Price = 0;
    }

    LibraryBook(String Title,int Price){  // parametrized constructor
        this.Title = Title;
        this.Price = Price;
    }
    void DisplayBook1(){ // displays information of default  constructor of B1
        System.out.println("The title of Book is:"+Title);
        System.out.println("The price of Book is:"+Price);
    }
    void DisplayBook2(){ // display the information of parametrized constructor of B2
        System.out.println("The title of Book is:"+Title);
        System.out.println("The price of Book is:"+Price);
    }

    public static void main(String[] args) {
        LibraryBook B1 = new LibraryBook();
        LibraryBook B2 = new LibraryBook("Introduction to Java Programming",1500);
        B1.DisplayBook1();
        B2.DisplayBook2();
    }

}
