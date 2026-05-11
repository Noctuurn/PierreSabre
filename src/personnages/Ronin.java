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

    public void provoquer(Yakuza adversaire){
        parler("Je t'ai retrouvé vermine, tu va payer pour ce que tu as fait à ce pauvre commerçant !");

        int force = honneur * 2;

        if(force >= adversaire.getReputation()){
            honneur++;
            parler("Je t'ai eu petit yakuza !");
            int gain = adversaire.perdre();
            gagnerArgent(gain);
        }
        else{
            honneur--;
            int perte = getArgent();
            perdreArgent(perte);
            parler("J'ai perdu contre ce yakuza, mon honneur et ma bourse en ont pris un coup.");
            adversaire.gagner(perte);
        }
    }
}
