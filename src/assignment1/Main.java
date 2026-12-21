package assignment1;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        System.out.print("Enter book title: ");
        String title = scanner.nextLine();
        System.out.print("Enter book price: ");
        while (!scanner.hasNextDouble()) {
            System.out.print("Enter a number: ");
            scanner.next();
        }
        double price = scanner.nextDouble();

        Book book1 = new Book(title, price, true);
        Book book2 = new Book();
        Book book3 = new Book("Java Basics", 40.0, true);
        Member member = new Member("Dana", 20, 0);
        Librarian librarian = new Librarian();

        System.out.println("Before: " + book2.getTitle() + ", $" + book2.getPrice());
        book2.setTitle("Abai Zholy");
        book2.setPrice(15.5);
        System.out.println("After: " + book2.getTitle() + ", $" + book2.getPrice());

        System.out.println("Discounted: " + book1.getDiscountedPrice(10));
        System.out.println("Can borrow: " + member.canBorrow());
        System.out.println("Member borrowed: " + member.borrowBook(book3));
        System.out.println("Books taken by " + member.getName() + ": " + member.getBorrowedCount());

        librarian.setSalary(500);
        System.out.println("Yearly salary: " + librarian.getYearlySalary());
        librarian.raiseSalary(10);
        System.out.println("New salary: " + librarian.getSalary());

        Book[] books = {book1, book2, book3};
        for (Book b : books) {
            System.out.println(b.getTitle() + " - $" + b.getPrice() + ", available: " + b.isAvailable());
        }

        System.out.println("Total books: " + Book.getTotalBooks());
        scanner.close();
    }
}