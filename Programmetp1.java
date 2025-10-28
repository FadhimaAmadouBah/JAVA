/**
 * Programme Java démontrant :
 * - La déclaration et l'initialisation d'un tableau d'entiers
 * - Le parcours avec une boucle for-each
 * - Le filtrage des entiers positifs avec une boucle for
 * - L'utilisation d'une énumération pour les mois de l'année
 * 
 * @author Ghislain AKINOCHO
 * @since 2025
 */

public class Programmetp1 {

    public static void main(String[] args) {
        // Déclaration et initialisation d’un tableau d’entiers
        int[] nombres = {5, -3, 12, 0, -7, 8};

        System.out.println("Tous les éléments du tableau :");
        // Parcours avec une boucle for-each
        for (int n : nombres) {
            System.out.println(n);
        }

        System.out.println("\nEntiers strictement positifs :");
        // Parcours avec une boucle for classique
        for (int i = 0; i < nombres.length; i++) {
            if (nombres[i] > 0) {
                System.out.println(nombres[i]);
            }
        }

        System.out.println("\nNombre de jours par mois :");
        // Parcours de l’énumération des mois
        for (Mois m : Mois.values()) {
            System.out.println(m + " : " + m.getJours() + " jours");
        }
    }

    /**
     * Énumération représentant les mois de l’année avec leur nombre de jours
     */
    enum Mois {
        JANVIER(31), FEVRIER(28), MARS(31), AVRIL(30),
        MAI(31), JUIN(30), JUILLET(31), AOUT(31),
        SEPTEMBRE(30), OCTOBRE(31), NOVEMBRE(30), DECEMBRE(31);

        private final int jours;

        /**
         * Constructeur de l’énumération Mois
         * @param jours Nombre de jours dans le mois
         */
        Mois(int jours) {
            this.jours = jours;
        }

        /**
         * @return Le nombre de jours du mois
         */
        public int getJours() {
            return jours;
        }
    }
}
