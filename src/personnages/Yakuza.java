package personnages;

public class Yakuza extends Humain{
    private int reputation = 4;
    private String clan;

    public Yakuza(String nom, int argent, String boisson,String clan) {
        super(nom, argent, boisson);
        this.clan = clan;
    }

    public void extorquer(Commercant victime){
        parler("Tiens, tiens, ne serait-ce pas un faible marchand qui passe par là ?");
        parler(victime.getNom()+", si tu tiens à la vie donne moi ta bourse !");
        int somme = victime.seFaireExtorquer();
        gagnerArgent(somme);
        parler("J'ai volé les "+somme+" de "+victime.getNom()+", ce qui me fait "+getArgent()+" sous dans ma poche !");
        this.reputation += 1;

    }

    public int getReputation() {
        return reputation;
    }

    public int perdre() {
        int perte = getArgent();
        perdreArgent(perte);
        reputation--;
        parler("J'ai perdu mon duel et mes "+perte+" sous, snif ... J'ai déshonoré le clan de "+ clan);
        return perte;
    }

    public void gagner(int gain){
        gagnerArgent(gain);
        reputation++;
        parler("Ce ronin pensait vraiment battre "+getNom()+" du clan de "+clan+" ? Je l'ai dépouillé de ses " +gain+ " sous");
    }
}
