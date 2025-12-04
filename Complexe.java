public class Complexe {
    private double re;
    private double im;

    ////////////// Constructeur
    public Complexe(double re, double im) {
        this.re = re;
        this.im = im;
    }

    //////////// retourner les informations du complexe sous forme de chaîne
    public String info() {
        return re + " + " + im + "i";
    }

    //////////////calculer le produit de this avec un autre complexe
    public Complexe produit(Complexe autre) {
        double newRe = this.re * autre.re - this.im * autre.im;
        double newIm = this.re * autre.im + this.im * autre.re;
        return new Complexe(newRe, newIm);
    }

    //////////////Méthode statique pour le calcule du produit de deux complexes passés en arguments
    public static Complexe produit(Complexe z1, Complexe z2) {
        double newRe = z1.re * z2.re - z1.im * z2.im;
        double newIm = z1.re * z2.im + z1.im * z2.re;
        return new Complexe(newRe, newIm);
    }
}