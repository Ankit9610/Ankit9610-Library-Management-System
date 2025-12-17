package com.library.librarysystem.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity // This tells Spring to make a table out of this class
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String author;
    private String isbn;

    //An empty constructor is required by JPA to create entity instances via reflection.
 
 

    public Book() {
    }

    // Parameterized constructor allows creating a Book object with specific values for title, author, 
    // and ISBN.Here in this project we have three values which we can see from GUI as well. 
    // First is the book name, second is the name of the author and third is ISBN Number.

    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    // We have created Getters and Setters here which provide access to the private fields of the class.
    // They are very essential for data encapsulation and allow frameworks  Spring Boot which has been used here to manipulate entity fields.
    // For example, book.getTitle() returns the title, while book.setTitle("New Title") updates it.

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
}