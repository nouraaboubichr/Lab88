package ma.fst.studentapi.service;
import ma.fst.studentapi.dto.*;
import ma.fst.studentapi.entity.Student;
import ma.fst.studentapi.exception.*;
import ma.fst.studentapi.mapper.StudentMapper;
import ma.fst.studentapi.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Objects;
@Service
@Transactional(readOnly=true)
public class StudentService {
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;
    public StudentService(StudentRepository studentRepository,StudentMapper studentMapper){
        this.studentRepository=studentRepository; this.studentMapper=studentMapper;
    }
    private Student find(Long id){
        return studentRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Étudiant introuvable avec l'id : "+id));
    }
    private void checkEmail(String email,Long id){
        studentRepository.findByEmailIgnoreCase(email.trim()).ifPresent(s->{
            if(!Objects.equals(s.getId(),id)) throw new DuplicateEmailException();
        });
    }
    @Transactional
    public StudentResponseDTO addStudent(StudentRequestDTO dto){
        checkEmail(dto.email(),null);
        return studentMapper.toResponseDTO(studentRepository.save(studentMapper.toEntity(dto)));
    }
    public List<StudentResponseDTO> getAllStudents(){
        return studentRepository.findAll().stream().map(studentMapper::toResponseDTO).toList();
    }
    public StudentResponseDTO getStudentById(Long id){return studentMapper.toResponseDTO(find(id));}
    @Transactional
    public StudentResponseDTO updateStudent(Long id,StudentRequestDTO dto){
        Student student=find(id); checkEmail(dto.email(),id);
        studentMapper.updateEntityFromDTO(dto,student);
        return studentMapper.toResponseDTO(studentRepository.save(student));
    }
    @Transactional
    public void deleteStudent(Long id){studentRepository.delete(find(id));}
}
