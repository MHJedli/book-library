package com.mh.booklibrary.functional;

import com.mh.booklibrary.dto.ApiResponse;
import com.mh.booklibrary.dto.BookRequestDTO;
import com.mh.booklibrary.dto.BookResponseDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
class BookFunctionalTest {

        @Autowired
        private TestRestTemplate restTemplate;

        @Test
        void createBook_thenGetById_shouldReturnSameBook() {
                BookRequestDTO request = BookRequestDTO.builder()
                                .title("Functional Test Book")
                                .author("Author")
                                .isbn("9780000000002")
                                .publishedYear(2024)
                                .genre("Tech")
                                .rating(4.0)
                                .description("desc")
                                .available(true)
                                .build();

                ResponseEntity<ApiResponse<BookResponseDTO>> created = restTemplate.exchange(
                                "/api/v1/books",
                                HttpMethod.POST,
                                new HttpEntity<>(request),
                                new ParameterizedTypeReference<>() {
                                });

                assertThat(created.getStatusCode()).isEqualTo(HttpStatus.CREATED);
                assertThat(created.getBody()).isNotNull();
                assertThat(created.getBody().isSuccess()).isTrue();

                Long id = created.getBody().getData().getId();

                ResponseEntity<ApiResponse<BookResponseDTO>> fetched = restTemplate.exchange(
                                "/api/v1/books/" + id,
                                HttpMethod.GET,
                                null,
                                new ParameterizedTypeReference<>() {
                                });

                assertThat(fetched.getStatusCode()).isEqualTo(HttpStatus.OK);
                assertThat(fetched.getBody().getData().getTitle()).isEqualTo("Functional Test Book");
        }

        @Test
        void deleteBook_thenGetById_shouldReturn404() {
                BookRequestDTO request = BookRequestDTO.builder()
                                .title("To Be Deleted")
                                .author("Author")
                                .isbn("9780000000003")
                                .publishedYear(2024)
                                .genre("Tech")
                                .rating(4.0)
                                .description("desc")
                                .available(true)
                                .build();

                ResponseEntity<ApiResponse<BookResponseDTO>> created = restTemplate.exchange(
                                "/api/v1/books",
                                HttpMethod.POST,
                                new HttpEntity<>(request),
                                new ParameterizedTypeReference<>() {
                                });

                assertThat(created.getStatusCode()).isEqualTo(HttpStatus.CREATED);
                Long id = created.getBody().getData().getId();

                restTemplate.delete("/api/v1/books/" + id);

                ResponseEntity<String> fetched = restTemplate.getForEntity(
                                "/api/v1/books/" + id, String.class);
                assertThat(fetched.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        }
}