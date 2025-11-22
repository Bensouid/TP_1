package com.Hamza;
import java.util.*;

public class PivotElements {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int choix;

        do {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1. Addition");
            System.out.println("2. Multiplication");
            System.out.println("3. Moyenne");
            System.out.println("4. Trouver le plus grand");
            System.out.println("0. Quitter");
            System.out.print("Choisissez une option : ");
            choix = sc.nextInt();

            switch (choix) {
                case 1:
                    System.out.print("Entrez le premier nombre : ");
                    int a1 = sc.nextInt();
                    System.out.print("Entrez le deuxième nombre : ");
                    int b1 = sc.nextInt();
                    System.out.println("Résultat = " + addition(a1, b1));
                    break;

                case 2:
                    System.out.print("Entrez le premier nombre : ");
                    int a2 = sc.nextInt();
                    System.out.print("Entrez le deuxième nombre : ");
                    int b2 = sc.nextInt();
                    System.out.println("Résultat = " + multiplication(a2, b2));
                    break;

                case 3:
                    System.out.print("Combien de valeurs ? ");
                    int n = sc.nextInt();
                    int[] tab = new int[n];
                    for (int i = 0; i < n; i++) {
                        System.out.print("Valeur " + (i + 1) + " : ");
                        tab[i] = sc.nextInt();
                    }
                    System.out.println("Moyenne = " + moyenne(tab));
                    break;

                case 4:
                    System.out.print("Combien de valeurs ? ");
                    int m = sc.nextInt();
                    int[] t = new int[m];
                    for (int i = 0; i < m; i++) {
                        System.out.print("Valeur " + (i + 1) + " : ");
                        t[i] = sc.nextInt();
                    }
                    System.out.println("Le maximum = " + maximum(t));
                    break;

                case 0:
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Option invalide !");
            }

        } while (choix != 0);

        sc.close();
    }

    // Méthode addition
    public static int addition(int a, int b) {
        return a + b;
    }

    // Méthode multiplication
    public static int multiplication(int a, int b) {
        return a * b;
    }

    // Méthode moyenne (varargs)
    public static double moyenne(int... valeurs) {
        int total = 0;
        for (int v : valeurs) {
            total += v;
        }
        return (double) total / valeurs.length;
    }

    // Méthode pour trouver le maximum
    public static int maximum(int... valeurs) {
        int max = valeurs[0];
        for (int v : valeurs) {
            if (v > max) {
                max = v;
            }
        }
        return max;
    }
}
