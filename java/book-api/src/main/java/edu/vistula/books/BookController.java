package edu.vistula.books;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
@RestController
@RequestMapping("/api/books")
public class BookController {
    public record BookRequest(String title, String description, String isbn, Long authorId) {}
    private final BookRepository repository;
    private final AuthorRepository authors;
    public BookController(BookRepository repository, AuthorRepository authors){this.repository=repository;this.authors=authors;}
    @GetMapping public List<Book> all(){return repository.findAll();}
    @GetMapping("/{id}") public Book get(@PathVariable Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Book create(@RequestBody BookRequest input){Book b=new Book(); apply(b,input); return repository.save(b);}
    @PutMapping("/{id}") public Book update(@PathVariable Long id,@RequestBody BookRequest input){Book existing=get(id); apply(existing,input); return repository.save(existing);}
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){repository.delete(get(id));}
    private void apply(Book b, BookRequest input){
        b.setTitle(input.title()); b.setDescription(input.description()); b.setIsbn(input.isbn());
        b.setAuthor(input.authorId()==null ? null : authors.findById(input.authorId()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND)));
    }
}
