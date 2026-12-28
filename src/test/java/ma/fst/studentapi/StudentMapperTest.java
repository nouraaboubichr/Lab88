package ma.fst.studentapi;
import ma.fst.studentapi.dto.*;
import ma.fst.studentapi.entity.Student;
import ma.fst.studentapi.mapper.StudentMapper;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class StudentMapperTest {
    private final StudentMapper mapper = new StudentMapper();
    private final StudentRequestDTO dto=new StudentRequestDTO("Sara","El Amrani","sara@example.com","Informatique",21);
    @Test void requestToEntity(){
        Student student=mapper.toEntity(dto);
        assertNull(student.getId()); assertEquals("Sara",student.getFirstName()); assertEquals(21,student.getAge());
    }
    @Test void entityToResponse(){
        Student student=mapper.toEntity(dto);student.setId(7L);
        assertEquals(new StudentResponseDTO(7L,"Sara","El Amrani","sara@example.com","Informatique",21),mapper.toResponseDTO(student));
    }
    @Test void updatePreservesId(){
        Student student=mapper.toEntity(dto);student.setId(7L);
        mapper.updateEntityFromDTO(new StudentRequestDTO("Sara","El Amrani","sara.new@example.com","Data Science",22),student);
        assertEquals(7L,student.getId());assertEquals("Data Science",student.getMajor());assertEquals(22,student.getAge());
    }
}
