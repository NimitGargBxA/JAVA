package Library_Management_System;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Book {
    private final String name;
    private Boolean isIssued = false;
    private final int noOfPages;

    Book(String name, int noOfPages) {
        this.name = name;
        this.noOfPages = noOfPages;
    }

    String getName() {
        return name;
    }

    int getNoOfPages() {
        return noOfPages;
    }

    Boolean getIsIssued() {
        return isIssued;
    }

    void setIsIssued() {
        this.isIssued = true;
    }

    void setIsReturned() {
        this.isIssued = false;
    }
}

class Library {
    static private int noOfBooks = 0;
    static private final ArrayList<Book> books = new ArrayList<Book>();

    void addBook(Book b) {
        books.add(b);
        noOfBooks++;
    }

    int getNoOfBooks() {
        return noOfBooks;
    }

    ArrayList<Book> getBooks() {
        return books;
    }
}

class Student {
    private int studentId;
    private String studentName;

    void setStudentId(int id) {
        this.studentId = id;
    }

    void setStudentname(String name) {
        this.studentName = name;
    }

    int getStudentId() {
        return studentId;
    }

    String getStudentname() {
        return studentName;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library l = new Library();

        while (true) {
            System.out.println("\nWelcome to Library Management System");
            System.out.println("Enter any option from below Menu: ");
            System.out.println("--------------------------------------");
            System.out.println("1. Add a book in the library");
            System.out.println("2. Issue a book in the library");
            System.out.println("3. Return a book in the library");
            System.out.println("4. Exit LMS");
            System.out.println("5. See All books in the library");

            Map<Book, Student> logs = new HashMap<>();
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Enter Book Details: ");
                    System.out.print("Name of the book: ");
                    String name = sc.next();
                    System.out.print("No of pages in the book: ");
                    int pages = sc.nextInt();
                    Book b = new Book(name, pages);
                    l.addBook(b);
                    System.out.println("Book is added in the library");
                    break;

                case 2:
                    System.out.println("Enter student id: ");
                    int id = sc.nextInt();
                    System.out.println("Enter student name: ");
                    String studentName = sc.next();

                    Student s = new Student();
                    s.setStudentId(id);
                    s.setStudentname(studentName);

                    ArrayList<Book> books = l.getBooks();
                    if (books.isEmpty()) {
                        System.out.println("No books available to issue.");
                        break;
                    }
                    System.out.println("Available Books:");
                    for (int i = 0; i < books.size(); i++) {
                        System.out.println(i + ". " + books.get(i).getName() +
                                (books.get(i).getIsIssued() ? " (Issued)" : ""));
                    }
                    System.out.print("Enter book no to issue: ");
                    int bookId = sc.nextInt();
                    if (bookId >= 0 && bookId < books.size()) {
                        Book findBook = books.get(bookId);
                        if (findBook.getIsIssued()) {
                            System.out.println("Book is already Issued.");
                        } else {
                            logs.put(findBook, s);
                            findBook.setIsIssued();
                            System.out.println("Book issued successfully.");
                        }
                    } else {
                        System.out.println("Invalid book number.");
                    }
                    break;

                case 3:
                    books = l.getBooks();
                    if (books.isEmpty()) {
                        System.out.println("No books available to return.");
                        break;
                    }
                    System.out.println("Issued Books:");
                    for (int i = 0; i < books.size(); i++) {
                        if (books.get(i).getIsIssued()) {
                            System.out.println(i + ". " + books.get(i).getName());
                        }
                    }
                    System.out.print("Enter book no to return: ");
                    int returnId = sc.nextInt();
                    if (returnId >= 0 && returnId < books.size()) {
                        Book returnBook = books.get(returnId);
                        if (returnBook.getIsIssued()) {
                            returnBook.setIsReturned();
                            System.out.println("Book returned successfully.");
                        } else {
                            System.out.println("This book was not issued.");
                        }
                    } else {
                        System.out.println("Invalid book number.");
                    }
                    break;

                case 4:
                    System.out.println("Exiting Library Management System...");
                    System.exit(0);

                case 5:
                    books = l.getBooks();
                    if (books.isEmpty()) {
                        System.out.println("No books in the library.");
                    } else {
                        System.out.println("Books in Library:");
                        for (int i = 0; i < books.size(); i++) {
                            System.out.println(i + ". " + books.get(i).getName() +
                                    " | Pages: " + books.get(i).getNoOfPages() +
                                    " | Status: " + (books.get(i).getIsIssued() ? "Issued" : "Available"));
                        }
                    }
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
