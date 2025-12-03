package guru.springframework.spring7webapp.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Data
@Entity
public class Publisher {

    @Id
    @GeneratedValue( strategy = GenerationType.AUTO )
    private Long id;
    private String publisherName;
    private String address;
    private String city;
    private String state;
    private String zip;

    @OneToMany(mappedBy = "publisher")
    private Set<Book> books = new HashSet<>();

    @Override
    public boolean equals( Object o ) {
        if ( o == null || getClass() != o.getClass() ) {
            return false;
        }

        Publisher publisher = ( Publisher ) o;
        return id.equals( publisher.id );
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return "{\"Publisher\":{"
                + "        \"id\":\"" + id + "\""
                + ",         \"publisherName\":\"" + publisherName + "\""
                + ",         \"address\":\"" + address + "\""
                + ",         \"city\":\"" + city + "\""
                + ",         \"state\":\"" + state + "\""
                + ",         \"zip\":\"" + zip + "\""
                + "}}";
    }
}
