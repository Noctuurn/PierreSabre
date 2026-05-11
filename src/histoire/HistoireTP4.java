package histoire;

import personnages.Commercant;
import personnages.Humain;
import personnages.Ronin;
import personnages.Yakuza;

public class HistoireTP4 {
    static void main() {
        System.out.println("\n------- TEST HUMAIN -------");
        Humain Prof = new Humain("Prof",54, "Kombucha");
        Prof.direBonjour();
        Prof.acheter("Boisson",12);
        Prof.boire();
        Prof.acheter("Jeu",2);
        Prof.acheter("Kimono",50);

        System.out.println("\n------- TEST COMMERÇANT -------");
        Commercant marco = new Commercant("Marco",20);
        marco.direBonjour();
        marco.seFaireExtorquer();
        marco.recevoir(15);
        marco.boire();

        System.out.println("\n------- TEST YAKUZA -------");
        Yakuza yaku = new Yakuza("Yaku Le Noir",30,"Whisky","Warsong");
        yaku.direBonjour();
        yaku.extorquer(marco);

        System.out.println("\n------- TEST RONIN -------");
        Ronin roro = new Ronin("Roro",60,"sochu");
        roro.direBonjour();
        roro.donner(marco);

        System.out.println("\n------- TEST DUEL -------");
        roro.provoquer(yaku);
    }
}
