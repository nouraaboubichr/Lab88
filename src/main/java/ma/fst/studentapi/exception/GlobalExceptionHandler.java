package ma.fst.studentapi.exception;
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import org.slf4j.*;
import java.util.LinkedHashMap;
@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log=LoggerFactory.getLogger(GlobalExceptionHandler.class);
    private ProblemDetail problem(HttpStatus status,String title,String detail){
        ProblemDetail p=ProblemDetail.forStatusAndDetail(status,detail);p.setTitle(title);return p;
    }
    @ExceptionHandler(ResourceNotFoundException.class)
    public ProblemDetail handleResourceNotFound(ResourceNotFoundException ex){
        return problem(HttpStatus.NOT_FOUND,"Ressource introuvable",ex.getMessage());
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidationException(MethodArgumentNotValidException ex){
        var errors=new LinkedHashMap<String,String>();
        ex.getBindingResult().getFieldErrors().forEach(e->errors.putIfAbsent(e.getField(),e.getDefaultMessage()));
        ProblemDetail p=problem(HttpStatus.BAD_REQUEST,"Erreur de validation","Veuillez corriger les champs invalides.");
        p.setProperty("errors",errors);return p;
    }
    @ExceptionHandler({HttpMessageNotReadableException.class,MethodArgumentTypeMismatchException.class})
    public ProblemDetail handleBadRequest(Exception ex){return problem(HttpStatus.BAD_REQUEST,"Requête invalide","Vérifiez le JSON et les paramètres.");}
    @ExceptionHandler(DuplicateEmailException.class)
    public ProblemDetail handleDuplicate(DuplicateEmailException ex){return problem(HttpStatus.CONFLICT,"Email déjà utilisé",ex.getMessage());}
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ProblemDetail handleIntegrity(DataIntegrityViolationException ex){return problem(HttpStatus.CONFLICT,"Conflit de données","Les données violent une contrainte de la base.");}
    @ExceptionHandler(Exception.class)
    public ProblemDetail handleGenericException(Exception ex){
        log.error("Erreur non prévue",ex);
        return problem(HttpStatus.INTERNAL_SERVER_ERROR,"Erreur interne du serveur","Une erreur inattendue s'est produite.");
    }
}
