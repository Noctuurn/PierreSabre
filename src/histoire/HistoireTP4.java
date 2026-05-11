package histoire;

import personnages.Commercant;
import personnages.Humain;

public class HistoireTP4 {
    static void main() {
        System.out.println("------- TEST HUMAIN -------");
        Humain Prof = new Humain("Prof",54, "Kombucha");
        Prof.direBonjour();
        Prof.acheter("Boisson",12);
        Prof.boire();
        Prof.acheter("Jeu",2);
        Prof.acheter("Kimono",50);

        System.out.println("------- TEST COMMERÇANT -------");
        Commercant Marchand = new Commercant("Marco",20);
        Marchand.direBonjour();
        Marchand.seFaireExtorquer();
        Marchand.recevoir(15);
        Marchand.boire();


    }
}
