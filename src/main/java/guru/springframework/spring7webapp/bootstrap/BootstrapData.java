package guru.springframework.spring7webapp.bootstrap;

import guru.springframework.spring7webapp.domain.Author;
import guru.springframework.spring7webapp.domain.Book;
import guru.springframework.spring7webapp.domain.Publisher;
import guru.springframework.spring7webapp.repositories.AuthorRepository;
import guru.springframework.spring7webapp.repositories.BookRepository;
import guru.springframework.spring7webapp.repositories.PublisherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BootstrapData implements CommandLineRunner {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;
    private final PublisherRepository publisherRepository;

    @Override
    public void run( String... args ) throws Exception {
        Author eric = new Author();
        eric.setFirstName( "Eric" );
        eric.setLastName( "Evans" );

        Book ddd = new Book();
        ddd.setTitle( "Domain Driven Design" );
        ddd.setIsbn( "978-0321125215" );

        Publisher publisher = new Publisher();
        publisher.setPublisherName("Pearson Benelux BV");
        publisher.setAddress("Kabelweg 37");
        publisher.setCity("Amsterdam");
        publisher.setState("North Holland");
        publisher.setZip( "1014" );

        Author ericSaved = authorRepository.save(eric);
        Book savedBook = bookRepository.save(ddd);
        Publisher savedPublisher = publisherRepository.save( publisher );

        savedBook.setPublisher( savedPublisher );
        savedPublisher.getBooks().add( savedBook );

        ericSaved.getBooks().add(savedBook);

        authorRepository.save(ericSaved);
        bookRepository.save(savedBook);

        System.out.println("In bootstrap");
        System.out.println("Author count: " + authorRepository.count());
        System.out.println("Books count: " + bookRepository.count());
        System.out.println("Publisher count: " + publisherRepository.count());
    }
}
