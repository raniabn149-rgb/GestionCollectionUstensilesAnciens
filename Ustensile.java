public abstract class Ustensile {
    private int annee;

    public Ustensile(int annee) {
        this.annee = annee;
    }

    public int getAnnee() {
        return annee;
    }

    public void setAnnee(int annee) {
        this.annee = annee;
    }

    public double calculerValeur() {
        int anneeActuelle = 2025;
        int age = anneeActuelle - annee;

        if (this instanceof AssietteCarree) {
            if (age <= 50) return 0;
            return 5 * (age - 50);
        }

        if (this instanceof AssietteRonde || this instanceof Cuillere) {
            if (age <= 50) return 0;
            return age - 50;
        }

        return 0;
    }
}
