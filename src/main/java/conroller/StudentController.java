package conroller;

import lombok.RequiredArgsConstructor;
import mapperDTO.StudentDTO;
import org.springframework.web.bind.annotation.*;
import service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/api/student")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @GetMapping
    public List<StudentDTO> getAllStudents(){
        return studentService.getAllStudents();

    }
    @PostMapping
    public StudentDTO createStudent(@RequestBody StudentDTO studentDto){
        return studentService.createStudent(studentDto);
    }
}
