package ma.fst.studentapi.controller;
import jakarta.validation.Valid;
import ma.fst.studentapi.dto.*;
import ma.fst.studentapi.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/students")
@Tag(name="Étudiants",description="Opérations CRUD avec DTO et Mapper")
public class StudentController {
    private final StudentService studentService;
    public StudentController(StudentService studentService){this.studentService=studentService;}
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary="Ajouter un étudiant")
    public StudentResponseDTO addStudent(@Valid @RequestBody StudentRequestDTO dto){return studentService.addStudent(dto);}
    @GetMapping @Operation(summary="Lister les étudiants")
    public List<StudentResponseDTO> getAllStudents(){return studentService.getAllStudents();}
    @GetMapping("/{id}") @Operation(summary="Rechercher un étudiant")
    public StudentResponseDTO getStudentById(@PathVariable("id") Long id){return studentService.getStudentById(id);}
    @PutMapping("/{id}") @Operation(summary="Modifier un étudiant")
    public StudentResponseDTO updateStudent(@PathVariable("id") Long id,@Valid @RequestBody StudentRequestDTO dto){return studentService.updateStudent(id,dto);}
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary="Supprimer un étudiant")
    public void deleteStudent(@PathVariable("id") Long id){studentService.deleteStudent(id);}
}
