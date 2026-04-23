package com.taller.bookstore.exception.custom;

public class AuthorHasBooksException extends RuntimeException {
    public AuthorHasBooksException(String authorName, long bookCount) {
        super("No se puede eliminar el autor '" + authorName + "' porque tiene " + bookCount + " libro(s) asociado(s)");
    }
}
