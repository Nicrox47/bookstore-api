package com.taller.bookstore.repository;

import com.taller.bookstore.entity.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    boolean existsByIsbn(String isbn);

    @Query("SELECT b FROM Book b JOIN FETCH b.author WHERE b.author.id = :authorId")
    List<Book> findByAuthorId(@Param("authorId") Long authorId);

    @Query("SELECT b FROM Book b JOIN b.categories c WHERE c.id = :categoryId")
    List<Book> findByCategoryId(@Param("categoryId") Long categoryId);

    @Query("SELECT b FROM Book b JOIN FETCH b.author")
    Page<Book> findAllWithAuthor(Pageable pageable);

    @Query("SELECT b FROM Book b JOIN FETCH b.author WHERE b.author.id = :authorId")
    Page<Book> findByAuthorIdPaged(@Param("authorId") Long authorId, Pageable pageable);

    @Query("SELECT b FROM Book b JOIN FETCH b.author JOIN b.categories c WHERE c.id = :categoryId")
    Page<Book> findByCategoryIdPaged(@Param("categoryId") Long categoryId, Pageable pageable);
}
