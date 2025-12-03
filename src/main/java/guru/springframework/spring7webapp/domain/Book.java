package guru.springframework.spring7webapp.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Data
@Entity
public class Book {

    @Id
    @GeneratedValue( strategy = GenerationType.AUTO )
    private Long id;
    private String title;
    private String isbn;

    @ManyToMany
    @JoinTable(name = "book_author", joinColumns = @JoinColumn(name = "book_id"), inverseJoinColumns = @JoinColumn(name = "author_id"))
    private Set<Author> authors = new HashSet<>();

    @ManyToOne
    private Publisher publisher;

    @Override
    public String toString() {
        return "{\"Book\":{"
                + "        \"id\":\"" + id + "\""
                + ",         \"title\":\"" + title + "\""
                + ",         \"isbn\":\"" + isbn + "\""
                + ",         \"author\":" + authors
                + "}}";
    }

    @Override
    public boolean equals( Object o ) {
        if ( o == null || getClass() != o.getClass() ) {
            return false;
        }

        Book book = ( Book ) o;
        return id.equals( book.id );
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
