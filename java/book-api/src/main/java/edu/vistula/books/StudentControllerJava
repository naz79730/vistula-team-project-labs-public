package edu.vistula.books;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/student")
public class StudentController {
    public record Student(String studentId, int groupId, String firstName, String lastName) {}
    @GetMapping public Student get(){ return new Student("naz79730", 11, "John", "Doe"); }
}
