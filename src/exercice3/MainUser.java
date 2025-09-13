package exercice3;

import java.io.FileWriter;
import java.io.IOException;

public class MainUser {
    public static void main(String[] args) {
        try {
            User u1 = new User("Alice", "alice@mail.com", "secret123", 22);
            System.out.println(u1);

            // Email invalide → devrait lancer InvalidUserException
            User u2 = new User("Bob", "bob.mail.com", "pass123", 30);
            System.out.println(u2);
            
        } catch (InvalidUserException e) {
            // Journalisation dans un fichier error.log
            try (FileWriter fw = new FileWriter("error.log", true)) {
                fw.write("Erreur de validation : " + e.getMessage() 
                        + System.lineSeparator());
            } catch (IOException ioEx) {
                // Si jamais l'écriture échoue
                ioEx.printStackTrace();
            }
        }
    }
}
