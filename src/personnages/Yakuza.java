package personnages;

public class Yakuza extends Humain{
    private int reputation = 0;

    public Yakuza(String nom, int argent, String boisson,String clan) {
        super(nom, argent, boisson);
    }

    public void extorquer(Commercant victime){
        parler("Tiens, tiens, ne serait-ce pas un faible marchand qui passe par là ?");
        parler(victime.getNom()+", si tu tiens à la vie donne moi ta bourse !");
        int somme = victime.seFaireExtorquer();
        gagnerArgent(somme);
        parler("J'ai volé les "+somme+" de "+victime.getNom()+", ce qui me fait "+getArgent()+" sous dans ma poche !");
        this.reputation += 1;

    }
}
