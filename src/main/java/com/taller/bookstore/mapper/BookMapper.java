package com.taller.bookstore.mapper;

import com.taller.bookstore.dto.request.BookRequest;
import com.taller.bookstore.dto.response.BookResponse;
import com.taller.bookstore.entity.Author;
import com.taller.bookstore.entity.Book;
import com.taller.bookstore.entity.Category;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class BookMapper {

    private final AuthorMapper authorMapper;
    private final CategoryMapper categoryMapper;

    public Book toEntity(BookRequest request, Author author, List<Category> categories) {
        return Book.builder()
                .title(request.getTitle())
                .price(request.getPrice())
                .stock(request.getStock())
                .isbn(request.getIsbn())
                .author(author)
                .categories(categories)
                .build();
    }

    public BookResponse toResponse(Book book) {
        return BookResponse.builder()
                .id(book.getId())
                .title(book.getTitle())
                .price(book.getPrice())
                .stock(book.getStock())
                .isbn(book.getIsbn())
                .author(authorMapper.toResponse(book.getAuthor()))
                .categories(book.getCategories().stream()
                        .map(categoryMapper::toResponse)
                        .collect(Collectors.toList()))
                .build();
    }
}
