package com.mh.booklibrary.service;

import org.springframework.data.domain.Pageable;

import com.mh.booklibrary.dto.BookRequestDTO;
import com.mh.booklibrary.dto.BookResponseDTO;
import com.mh.booklibrary.dto.PageResponse;

import java.util.List;

public interface BookService {
    PageResponse<BookResponseDTO> getAllBooks(Pageable pageable);

    BookResponseDTO getBookById(Long id);

    BookResponseDTO getBookByIsbn(String isbn);

    BookResponseDTO createBook(BookRequestDTO request);

    BookResponseDTO updateBook(Long id, BookRequestDTO request);

    void deleteBook(Long id);

    List<BookResponseDTO> searchBooks(String query);

    List<BookResponseDTO> getBooksByAuthor(String author);

    List<BookResponseDTO> getBooksByGenre(String genre);

    List<BookResponseDTO> getAvailableBooks();

    List<BookResponseDTO> getBooksByMinRating(Double minRating);

    BookResponseDTO toggleAvailability(Long id);
}
