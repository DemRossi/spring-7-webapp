package guru.springframework.spring7webapp.bootstrap;

import guru.springframework.spring7webapp.domain.Author;
import guru.springframework.spring7webapp.domain.Book;
import guru.springframework.spring7webapp.repositories.AuthorRepository;
import guru.springframework.spring7webapp.repositories.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BootstrapData implements CommandLineRunner {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    @Override
    public void run( String... args ) throws Exception {
        Author eric = new Author();
        eric.setFirstName( "Eric" );
        eric.setLastName( "Evans" );

        Book ddd = new Book();
        ddd.setTitle( "Domain Driven Design" );
        ddd.setIsbn( "978-0321125215" );
//        ddd.getAuthor().add( eric );

        Author ericSaved = authorRepository.save(eric);
        Book savedBook = bookRepository.save(ddd);

        ericSaved.getBooks().add(savedBook);

        authorRepository.save(ericSaved);

        System.out.println("In bootstrap");
        System.out.println("Author count: " + authorRepository.count());
        System.out.println("Books count: " + bookRepository.count());
    }
}
