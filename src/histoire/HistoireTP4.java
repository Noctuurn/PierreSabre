package histoire;

import personnages.Humain;

public class HistoireTP4 {
    static void main() {
        Humain Prof = new Humain(54, "Prof", "Kombucha");
        Prof.direBonjour();
        Prof.acheter("Boisson",12);
        Prof.boire("Kombucha");
        Prof.acheter("Jeu",2);
        Prof.acheter("Kimono",50);
    }
}
