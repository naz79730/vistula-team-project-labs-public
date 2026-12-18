package edu.vistula.books;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookRepository repository;
    public BookController(BookRepository repository){this.repository=repository;}
    @GetMapping public List<Book> all(){return repository.findAll();}
    @GetMapping("/{id}") public Book get(@PathVariable Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Book create(@RequestBody Book book){Book b=new Book(book.getTitle(),book.getDescription()); b.setIsbn(book.getIsbn()); return repository.save(b);}
    @PutMapping("/{id}") public Book update(@PathVariable Long id,@RequestBody Book input){
        Book existing=get(id); existing.setTitle(input.getTitle()); existing.setDescription(input.getDescription()); existing.setIsbn(input.getIsbn()); return repository.save(existing);
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){repository.delete(get(id));}
}
