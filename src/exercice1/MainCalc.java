package exercice1;

import java.util.Scanner;

public class MainCalc {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        
        // Pour Interface console interactive pour saisir dynamiquement les opérations et les valeurs.
        Scanner sc = new Scanner(System.in);

        System.out.println("=== *** Calculatrice interactive *** ===");
        System.out.println("Opérations disponibles : add, sub, mul, div, mod, pow, sqrt, quit");

        while (true) {
            System.out.print("\nEntrez une opération : ");
            String op = sc.next();

            if (op.equalsIgnoreCase("quit")) {
                System.out.println("Fin du programme.");
                break;
            }

            try {
                double a = 0, b = 0;

                if (op.equalsIgnoreCase("sqrt")) {
                    System.out.print("a = ");
                    a = sc.nextDouble();
                    System.out.println("Résultat : " + calc.sqrt(a));
                } else {
                    System.out.print("a = ");
                    a = sc.nextDouble();
                    System.out.print("b = ");
                    b = sc.nextDouble();

                    switch (op.toLowerCase()) {
                        case "add": System.out.println("Résultat : " + calc.add(a, b)); break;
                        case "sub": System.out.println("Résultat : " + calc.sub(a, b)); break;
                        case "mul": System.out.println("Résultat : " + calc.mul(a, b)); break;
                        case "div": System.out.println("Résultat : " + calc.div(a, b)); break;
                        case "mod": System.out.println("Résultat : " + calc.mod(a, b)); break;
                        case "pow": System.out.println("Résultat : " + calc.pow(a, b)); break;
                        default: System.out.println("Opération inconnue");
                    }
                }
            } catch (Exception ex) {
                System.err.println("Erreur : " + ex.getMessage());
                sc.nextLine(); 
            }
        }

        sc.close();
    }
}
