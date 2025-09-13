package exercice2;

import java.io.*;
import java.util.*;

/**
 * Classe utilitaire pour lire un fichier de nombres entiers.
 */
public class FileUtil {

    /**
     * Lit toutes les lignes du fichier spécifié, convertit chacune
     * en Integer, et renvoie la liste des valeurs valides.
     *
     * @param path chemin vers le fichier (par ex. "numbers.txt")
     * @return liste des entiers lus (vide en cas d’erreur)
     */
    public static List<Integer> readNumbers(String path) {
        List<Integer> list = new ArrayList<>();

        // try-with-resources : le BufferedReader sera fermé automatiquement
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            // Parcours ligne par ligne jusqu’à la fin du fichier
            while ((line = reader.readLine()) != null) {
                line = line.trim();            // suppression des espaces en début/fin
                if (line.isEmpty()) continue;  // ignorer les lignes vides

                // Conversion de la chaîne en entier
                list.add(Integer.parseInt(line));
            }

        } catch (IOException e) {
            // Gestion des erreurs d’E/S (fichier introuvable, permission…)
            System.err.println("I/O error: " + e.getMessage());

        } catch (NumberFormatException e) {
            // Gestion des lignes non convertibles en entier
            System.err.println("Format invalide dans le fichier: " + e.getMessage());
        }

        // Retourne la liste (peut être partiellement remplie)
        return list;
    }
    
    // 5 extensions
    public static int[] readNumbersArray(String path) {
        List<Integer> list = readNumbers(path);
        int[] array = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            array[i] = list.get(i);
        }
        return array; //Retourner un tableau
    }

    /**
     * Calcule et affiche les statistiques basiques : somme, moyenne, min, max.
     */
    public static void printStats(List<Integer> list) {
        if (list.isEmpty()) {
            System.out.println("Aucune donnée à analyser.");
            return;
        }

        int sum = 0;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int n : list) {
            sum += n;
            if (n < min) min = n;
            if (n > max) max = n;
        }

        double avg = sum / (double) list.size();

        System.out.println("Statistiques :");
        System.out.println("- Somme = " + sum);
        System.out.println("- Moyenne = " + avg);
        System.out.println("- Min = " + min);
        System.out.println("- Max = " + max);
    }
}
