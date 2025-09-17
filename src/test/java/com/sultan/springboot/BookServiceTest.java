package com.sultan.springboot;


import com.sultan.springboot.model.Book;
import com.sultan.springboot.repository.BookRepository;
import com.sultan.springboot.service.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class BookServiceTest {
    @InjectMocks
    private BookService bookService;

    @Mock
    private BookRepository bookRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    void testGetBookById() {
        Book book = new Book("Spring Boot", "Jack", "1234567");
        book.setId(1L);

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        Optional<Book> foundBook = bookService.getBookById(1L);

        assertEquals("Spring Boot", foundBook.get().getTitle());
    }
}
