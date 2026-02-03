package com.dev.library.config;

import com.dev.library.model.Author;
import com.dev.library.model.Book;
import com.dev.library.model.Loan;
import com.dev.library.model.User;
import com.dev.library.model.enums.Status;
import com.dev.library.repository.AuthorRepository;
import com.dev.library.repository.BookRepository;
import com.dev.library.repository.LoanRepository;
import com.dev.library.repository.UserRepository;
import org.jspecify.annotations.NullMarked;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.Arrays;

@Configuration
@Profile("test")
public class Test implements CommandLineRunner {

    private final UserRepository userRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private LoanRepository loanRepository;

    public Test(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    @NullMarked
    public void run(String... args) throws Exception {

        Author a1 = new Author(null, "George R Martin");
        Author a2 = new Author(null, "Agatha Christie");
        Author a3 = new Author(null, "Montero Lobato");

        authorRepository.saveAll(Arrays.asList(a1,a2,a3));

        Book b1, b2, b3;
        b1 = new Book(null, "Knight of the seven kingdoms", Status.AVAILABLE, a1);
        b2 = new Book(null, "The Seven Dials Mystery", Status.BORROWED, a2);
        b3 = new Book(null, "Turma da Mônica", Status.DELAYED, a3);

        bookRepository.saveAll(Arrays.asList(b1,b2,b3));

        User u1, u2, u3;
        Loan l1, l2;

        u1 = new User(null, "Maria Eduarda Corrêa da Silva", "mecs@email.com", "12312", "134.223.671-11");
        u2 = new User(null, "Artur Gonçalves Caetano", "artgon@email.com", "12412", "111.331.324-11");
        u3 = new User(null, "Gian Valentino", "gian@email.com", "11111", "111.111.111-11");

        l1 = new Loan(null, u1, b2);
        l2 = new Loan(null, u3, b3);

        userRepository.saveAll(Arrays.asList(u1,u2,u3));
        loanRepository.saveAll(Arrays.asList(l1,l2));
    }
}
