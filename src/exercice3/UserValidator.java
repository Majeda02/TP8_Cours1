package exercice3;

import java.util.regex.Pattern;

public class UserValidator {
    // Regex simple pour email : "texte@texte.domaine"
    private static final Pattern EMAIL_REGEX =
        Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    /** Vérifie email et lève exception si invalide */
    public static void validateEmail(String email) throws InvalidEmailException {
        if (email == null || !EMAIL_REGEX.matcher(email).matches()) {
            throw new InvalidEmailException("Email invalide : " + email);
        }
    }

    /** Vérifie longueur minimale du mot de passe */
    public static void validatePassword(String password) throws InvalidUserException {
        if (password == null || password.length() < 6) {
            throw new InvalidUserException("Mot de passe trop court (<6 caractères)");
        }
    }

    /** Vérifie que l’utilisateur a au moins 18 ans */
    public static void validateAge(int age) throws UnderageException {
        if (age < 18) {
            throw new UnderageException("Âge insuffisant : " + age + " ans");
        }
    }
}
