package personnages;

public class Ronin extends Humain {
    int honneur = 1;

    public Ronin(String nom, int argent, String boisson) {
        super(nom, argent, boisson);
    }

    public void donner(Commercant beneficiaire){
        int somme = getArgent() / 10;
        parler(beneficiaire.getNom()+", prend ces "+somme+" sous.");
        beneficiaire.recevoir(somme);
    }
}
