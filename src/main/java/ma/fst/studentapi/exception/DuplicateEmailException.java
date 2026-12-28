package ma.fst.studentapi.exception;
public class DuplicateEmailException extends RuntimeException {
    public DuplicateEmailException(){super("Cette adresse email est déjà utilisée.");}
}
