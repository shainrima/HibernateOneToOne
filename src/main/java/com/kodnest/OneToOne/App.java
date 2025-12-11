package com.kodnest.OneToOne;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter title:");
        String title = scan.nextLine();

        System.out.println("Enter price:");
        int price = scan.nextInt();

        System.out.println("Enter noOfPages:");
        int pages = scan.nextInt();
        scan.nextLine(); // consume leftover newline

        Book book = new Book(title, price, pages);

        System.out.println("Enter author name:");
        String name = scan.nextLine();

        System.out.println("Enter gender:");
        String gender = scan.nextLine();

        System.out.println("Enter age:");
        int age = scan.nextInt();
        scan.nextLine(); // consume leftover newline

        System.out.println("Enter address:");
        String address = scan.nextLine();

        Author author = new Author(name, gender, age, address);

        // Only one direction
        book.setAuthor(author);

        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // Persist book → automatically persists author because of CascadeType.ALL
        session.persist(book);

        tx.commit();
        session.close();

        System.out.println("Saved successfully (Unidirectional One-to-One)!");
    }
}
