package service;

import lombok.RequiredArgsConstructor;
import mapperDTO.StudentDTO;
import entity.Student;
import mapperDTO.StudentMapper;
import org.springframework.stereotype.Service;
import repository.StudentRepository;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public List<StudentDTO> getAllStudents(){
        return studentRepository.findAll()
                .stream()
                .map(studentMapper::toDto)
                .toList();

    }
    public StudentDTO createStudent(StudentDTO studentDTO){
        Student student = studentMapper.toEntity(studentDTO);
        Student saved = studentRepository.save(student);
        return studentMapper.toDto(saved);
    }
}
