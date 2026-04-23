package com.taller.bookstore.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Builder
public class BookResponse {
    private Long id;
    private String title;
    private BigDecimal price;
    private Integer stock;
    private String isbn;
    private AuthorResponse author;
    private List<CategoryResponse> categories;
}
