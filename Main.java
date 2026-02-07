import java.util.Scanner;

import LibraryManagementSystem.Book;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add Book");
            System.out.println("2.View Books");
            System.out.println("3.Search Book");
            System.out.println("4.Borrow Book");
            System.out.println("5.Return Book");
            System.out.println("6.View History");
            System.out.println("7.Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Author: ");
                    String author = sc.nextLine();

                    library.addBook(new Book(id, title, author));
                    break;

                case 2:
                    library.displayBooks();
                    break;

                case 3:
                    System.out.print("Enter title or author: ");
                    library.searchBook(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Book ID: ");
                    int bId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("User name: ");
                    library.borrowBook(bId, sc.nextLine());
                    break;

                case 5:
                    System.out.print("Book ID: ");
                    library.returnBook(sc.nextInt());
                    break;

                case 6:
                    library.showBorrowHistory();
                    break;

                case 7:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
