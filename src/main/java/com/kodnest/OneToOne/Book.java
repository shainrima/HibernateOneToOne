package com.kodnest.OneToOne;

import java.util.Objects;

import jakarta.persistence.*;

@Entity
@Table
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    @Column
    String name;

    @Column
    int price;

    @Column
    int noOfPages;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "author_id")
    Author author;

    public Book() {}

    public Book(int id, String name, int price, int noOfPages, Author author) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.noOfPages = noOfPages;
        this.author = author;
    }

    public Book(String name, int price, int noOfPages, Author author) {
        this.name = name;
        this.price = price;
        this.noOfPages = noOfPages;
        this.author = author;
    }

    public Book(String name, int price, int noOfPages) {
        this.name = name;
        this.price = price;
        this.noOfPages = noOfPages;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getPrice() { return price; }
    public void setPrice(int price) { this.price = price; }

    public int getNoOfPages() { return noOfPages; }
    public void setNoOfPages(int noOfPages) { this.noOfPages = noOfPages; }

    public Author getAuthor() { return author; }
    public void setAuthor(Author author) { this.author = author; }

    @Override
    public String toString() {
        return "Book [id=" + id + ", name=" + name + ", price=" + price +
               ", noOfPages=" + noOfPages + ", author=" + author + "]";
    }
}
