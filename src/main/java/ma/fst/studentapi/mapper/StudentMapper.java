package ma.fst.studentapi.mapper;
import ma.fst.studentapi.dto.*;
import ma.fst.studentapi.entity.Student;
import org.springframework.stereotype.Component;
import java.util.Locale;
@Component
public class StudentMapper {
    public Student toEntity(StudentRequestDTO dto) {
        Student student = new Student();
        updateEntityFromDTO(dto,student);
        return student;
    }
    public StudentResponseDTO toResponseDTO(Student student) {
        return new StudentResponseDTO(student.getId(),student.getFirstName(),student.getLastName(),student.getEmail(),student.getMajor(),student.getAge());
    }
    public void updateEntityFromDTO(StudentRequestDTO dto,Student student) {
        student.setFirstName(dto.firstName().trim());
        student.setLastName(dto.lastName().trim());
        student.setEmail(dto.email().trim().toLowerCase(Locale.ROOT));
        student.setMajor(dto.major().trim());
        student.setAge(dto.age());
    }
}
