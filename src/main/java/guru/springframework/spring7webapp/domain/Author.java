package guru.springframework.spring7webapp.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Data
@Entity
public class Author {

    @Id
    @GeneratedValue( strategy = GenerationType.AUTO )
    private Long id;
    private String firstName;
    private String lastName;

    @ManyToMany(mappedBy = "authors")
    private Set<Book> books = new HashSet<>();

    @Override
    public String toString() {
        return "{\"Author\":{"
                + "        \"id\":\"" + id + "\""
                + ",         \"firstName\":\"" + firstName + "\""
                + ",         \"lastName\":\"" + lastName + "\""
                + ",         \"books\":" + books
                + "}}";
    }

    @Override
    public boolean equals( Object o ) {
        if ( o == null || getClass() != o.getClass() ) {
            return false;
        }

        Author author = ( Author ) o;
        return id.equals( author.id );
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
