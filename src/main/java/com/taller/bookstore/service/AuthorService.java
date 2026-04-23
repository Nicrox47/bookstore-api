package com.taller.bookstore.service;

import com.taller.bookstore.dto.request.AuthorRequest;
import com.taller.bookstore.dto.response.AuthorResponse;
import com.taller.bookstore.dto.response.BookResponse;

import java.util.List;

public interface AuthorService {
    List<AuthorResponse> findAll();
    AuthorResponse findById(Long id);
    AuthorResponse create(AuthorRequest request);
    AuthorResponse update(Long id, AuthorRequest request);
    void delete(Long id);
    List<BookResponse> findBooksByAuthor(Long authorId);
}
