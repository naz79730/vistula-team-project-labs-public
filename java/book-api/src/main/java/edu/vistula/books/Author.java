package edu.vistula.books;
import jakarta.persistence.*;
@Entity
public class Author {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    public Author() {}
    public Author(String firstName,String lastName){this.firstName=firstName;this.lastName=lastName;}
    public Long getId(){return id;}
    public String getFirstName(){return firstName;}
    public void setFirstName(String firstName){this.firstName=firstName;}
    public String getLastName(){return lastName;}
    public void setLastName(String lastName){this.lastName=lastName;}
}
