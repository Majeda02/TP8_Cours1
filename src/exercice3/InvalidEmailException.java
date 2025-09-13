package exercice3;

public class InvalidEmailException extends InvalidUserException {
    public InvalidEmailException(String message) {
        super(message);
    }
}