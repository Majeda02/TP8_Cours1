package exercice2;

import java.util.*;

/**
 * Programme de test pour FileUtil.readNumbers.
 */



public class MainFile {
    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);

    	//Demander le chemin du fichier à l’utilisateur via Scanner
        System.out.print("Chemin du fichier à lire : ");
        String path = sc.nextLine();

       
        List<Integer> nums = FileUtil.readNumbers(path);

       
        System.out.println("Nombres lus : " + nums);

        //Statistiques
        FileUtil.printStats(nums);

       
        int[] array = FileUtil.readNumbersArray(path);
        System.out.println("Tableau d'entiers : " + Arrays.toString(array));

        sc.close();
}
}