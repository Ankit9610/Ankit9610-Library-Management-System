package com.library.librarysystem.repository;

import com.library.librarysystem.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;





//Book: This entity class in our project will get managed by this repository.
 
//JpaRepository: Spring Data JPA interface that provides CRUD (Create, Read, Update, Delete) operations which is one of the main requirements of our assessment and it will also perform some additional database query methods.
 
//Repository: Marks this interface as a Spring Repository bean, which allows Spring to detect and manage it for dependency injection.





@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    // JpaRepository gives us all CRUD operations save(), findAll(), findById(), deleteById() automaticaally..
}