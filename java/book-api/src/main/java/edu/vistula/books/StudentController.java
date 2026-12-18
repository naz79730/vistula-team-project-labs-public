package edu.vistula.books;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/student")
public class StudentController {
    private static final Logger log = LoggerFactory.getLogger(StudentController.class);
    public record Student(String studentId, int groupId, String firstName, String lastName) {}
    @GetMapping public Student get(){ return new Student("naz79730", 11, "John", "Doe"); }
    @PostMapping public Student post(@RequestBody Student s){
        log.info("Info from studentId=naz79730 studentId={} firstName={} lastName={}", s.studentId(), s.firstName(), s.lastName());
        return s;
    }
}
