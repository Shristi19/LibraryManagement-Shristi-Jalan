package com.library.config;

import com.library.domain.entity.Book;
import com.library.domain.entity.User;
import com.library.domain.enums.UserRole;
import com.library.repository.BookRepository;
import com.library.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class DataInitializer {

    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    public CommandLineRunner initData() {
        return args -> {
            // Create sample users
            if (userRepository.count() == 0) {
                log.info("Initializing sample users...");

                User librarian = User.builder()
                        .email("librarian@library.com")
                        .password(passwordEncoder.encode("password123"))
                        .firstName("John")
                        .lastName("Librarian")
                        .phoneNumber("1234567890")
                        .role(UserRole.LIBRARIAN)
                        .active(true)
                        .address("123 Library St")
                        .build();

                User client1 = User.builder()
                        .email("client1@library.com")
                        .password(passwordEncoder.encode("password123"))
                        .firstName("Alice")
                        .lastName("Reader")
                        .phoneNumber("9876543210")
                        .role(UserRole.CLIENT)
                        .active(true)
                        .address("456 Book Ave")
                        .build();

                User client2 = User.builder()
                        .email("client2@library.com")
                        .password(passwordEncoder.encode("password123"))
                        .firstName("Bob")
                        .lastName("Bookworm")
                        .phoneNumber("5555555555")
                        .role(UserRole.CLIENT)
                        .active(true)
                        .address("789 Reading Rd")
                        .build();

                userRepository.save(librarian);
                userRepository.save(client1);
                userRepository.save(client2);

                log.info("Sample users created successfully");
            }

            // Create sample books
            if (bookRepository.count() == 0) {
                log.info("Initializing sample books...");

                Book book1 = Book.builder()
                        .isbn("9780134685991")
                        .title("Effective Java")
                        .author("Joshua Bloch")
                        .publisher("Addison-Wesley")
                        .publicationYear(2018)
                        .genre("Programming")
                        .description("The definitive guide to Java programming best practices")
                        .totalCopies(5)
                        .availableCopies(5)
                        .price(new BigDecimal("45.99"))
                        .active(true)
                        .build();

                Book book2 = Book.builder()
                        .isbn("9780132350884")
                        .title("Clean Code")
                        .author("Robert C. Martin")
                        .publisher("Prentice Hall")
                        .publicationYear(2008)
                        .genre("Programming")
                        .description("A handbook of agile software craftsmanship")
                        .totalCopies(3)
                        .availableCopies(3)
                        .price(new BigDecimal("42.99"))
                        .active(true)
                        .build();

                Book book3 = Book.builder()
                        .isbn("9780201616224")
                        .title("The Pragmatic Programmer")
                        .author("Andrew Hunt, David Thomas")
                        .publisher("Addison-Wesley")
                        .publicationYear(1999)
                        .genre("Programming")
                        .description("Your journey to mastery")
                        .totalCopies(4)
                        .availableCopies(4)
                        .price(new BigDecimal("39.99"))
                        .active(true)
                        .build();

                Book book4 = Book.builder()
                        .isbn("9780596009205")
                        .title("Head First Design Patterns")
                        .author("Eric Freeman, Elisabeth Robson")
                        .publisher("O'Reilly Media")
                        .publicationYear(2004)
                        .genre("Programming")
                        .description("A brain-friendly guide to design patterns")
                        .totalCopies(2)
                        .availableCopies(2)
                        .price(new BigDecimal("49.99"))
                        .active(true)
                        .build();

                Book book5 = Book.builder()
                        .isbn("9780136083252")
                        .title("Domain-Driven Design")
                        .author("Eric Evans")
                        .publisher("Addison-Wesley")
                        .publicationYear(2003)
                        .genre("Software Architecture")
                        .description("Tackling complexity in the heart of software")
                        .totalCopies(3)
                        .availableCopies(3)
                        .price(new BigDecimal("54.99"))
                        .active(true)
                        .build();

                bookRepository.save(book1);
                bookRepository.save(book2);
                bookRepository.save(book3);
                bookRepository.save(book4);
                bookRepository.save(book5);

                log.info("Sample books created successfully");
            }

            log.info("=".repeat(80));
            log.info("Application initialized with sample data");
            log.info("=".repeat(80));
            log.info("Sample Credentials:");
            log.info("  Librarian: librarian@library.com / password123");
            log.info("  Client 1:  client1@library.com / password123");
            log.info("  Client 2:  client2@library.com / password123");
            log.info("=".repeat(80));
            log.info("API Documentation: http://localhost:8080/swagger-ui.html");
            log.info("H2 Console: http://localhost:8080/h2-console");
            log.info("=".repeat(80));
        };
    }
}