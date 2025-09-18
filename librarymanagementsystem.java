package project;
import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;

class Book{
    private String title;
    private String author;
    private boolean isissued;

    public Book(String title,String author){
        this.title=title;
        this.author=author;
        this.isissued=false;   
    }

    public String gettitle(){
        return title;
    }

    public String getauthor(){
        return author;
    }

    public boolean getisissued(){
        return isissued;
    }

    public void setisissued(boolean isissued){
        this.isissued=isissued;
    }
}

public class librarymanagementsystem {
    private Map<String,Book> books;
    private Scanner scanner;

    public librarymanagementsystem(){
        books=new HashMap<>();
        scanner = new Scanner(System.in);

    }

    public void addBook(){
        System.out.println("enter book title: ");
        String title = scanner.nextLine();
        System.out.println("enter book author: ");
        String author=scanner.nextLine();

        Book book =new Book(title,author);
        books.put(title,book);
        System.out.println("book added sucessfully..!");
    }

    public void issuebook(){
        System.out.println("Enter book title to issue: ");
        String title=scanner.nextLine();

        if(books.containsKey(title)){
            Book book =books.get(title);
            if(!book.getisissued()){
                book.setisissued(true);
                System.out.println("Book issued sucessfully..!");
            }
            else{
                System.out.println("book is already issued:");
            }
        }
        else{
            System.out.println("Book not found: ");
        }
    }

    public void returnBook(){
        System.out.println("Enter book title to return: ");
        String title = scanner.nextLine();

        if(books.containsKey(title)){
            Book book =books.get(title);
            if(book.getisissued()){
                book.setisissued(false);
                System.out.println("Book returned sucessfully..!");
            }
            else{
                System.out.println("book is not issued:");
            }
        }
        else{
            System.out.println("Book not found: ");
        }
    }

    public void displayBooks(){
        System.out.println("List of books :");
        for(Book book : books.values()){
            String status = book.getisissued() ? "issued": "available";
            System.out.println(book.gettitle()+" by "+book.getauthor()+" _ " + status);
        }
    }

    public void run(){
        while (true) {
            System.out.println("1. Add book");
            System.out.println("2. Issue book");
            System.out.println("3. Return book");
            System.out.println("4. Display books");
            System.out.println("5. Exit");
            System.out.println("Choose an option");
            int option=scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    addBook();
                    break;
                case 2:
                    issuebook();
                    break;
                case 3:
                    returnBook();
                    break;
                case 4:
                    displayBooks();
                    break;
                case 5:
                    System.out.println("exiting....");
                    return;
                default:
                    System.out.println("invalid option, Please chosse again.");
            }
        }
    }
    public static void main(String[] args) {
        librarymanagementsystem system=new librarymanagementsystem();
        system.run();
    }
}
