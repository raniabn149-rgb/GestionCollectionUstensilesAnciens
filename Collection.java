public class Collection {

    public static void main(String[] args) {

        Ustensile[] us = new Ustensile[5];

        us[0] = new AssietteRonde(1943, 4.2);
        us[1] = new AssietteCarree(1943, 5.3);
        us[2] = new Cuillere(1960, 12.5);
        us[3] = new AssietteRonde(1975, 3.0);
        us[4] = new Cuillere(1910, 10.0);

        afficherCuilleres(us);
        afficherSurfaceAssiettes(us);
        afficherValeurTotale(us);
    }

    public static void afficherCuilleres(Ustensile[] us) {
        int count = 0;

        for (Ustensile u : us) {
            if (u instanceof Cuillere) count++;
        }

        System.out.println("Il y a " + count + " cuillères.");
    }

    public static void afficherSurfaceAssiettes(Ustensile[] us) {
        double total = 0;

        for (Ustensile u : us) {
            if (u instanceof Assiette) {
                total += ((Assiette) u).calculerSurface();
            }
        }

        System.out.println("Surface totale des assiettes : " + total);
    }

    public static void afficherValeurTotale(Ustensile[] us) {
        double total = 0;

        for (Ustensile u : us) {
            total += u.calculerValeur();
        }

        System.out.println("Valeur totale de la collection : " + total);
    }
}
