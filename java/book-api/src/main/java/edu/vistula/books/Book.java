package edu.vistula.books;
import jakarta.persistence.*;
@Entity
public class Book {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
    private String isbn;
    @ManyToOne private Author author;
    public Book() {}
    public Book(String title,String description){this.title=title;this.description=description;}
    public Long getId(){return id;}
    public String getTitle(){return title;}
    public void setTitle(String title){this.title=title;}
    public String getDescription(){return description;}
    public void setDescription(String description){this.description=description;}
    public String getIsbn(){return isbn;}
    public void setIsbn(String isbn){this.isbn=isbn;}
    public void setAuthor(Author author){this.author=author;}
    public Long getAuthorId(){return author==null?null:author.getId();}
    @Transient public String getStudentId(){return "naz79730";}
}
