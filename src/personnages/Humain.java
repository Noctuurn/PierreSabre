package personnages;


public class Humain {
 private String nom;
 private String boisson;
 private  int argent;

 public String getNom() {
  return nom;
 }

 public int getArgent() {
  return argent;
 }

 private void parler(String texte){
  System.out.println(nom + " : " + texte);
 }

 public void direBonjour(){
  parler("Bonjour ! Je m'appelle "+getNom()+" et j'aime boire du "+this.boisson+" !");
 }

 public void boire(String consommable){
  parler("Mmmm, un bon verre de "+consommable+" ! GLOUPS !");
 }

 public void acheter(String bien, int prix){
  if(argent >= prix){
     parler("J'ai "+getArgent()+" sous en poche. Je vais pouvoir m'offrir ce "+bien+" à un prix de "+prix+" !");
     argent -= prix;
  }
  if(argent < prix){
   parler("Je n'ai pas assez d'argent pour m'offrir "+bien+" à "+prix+" sous. Il me manque "+(prix-getArgent())+" sous !");
  }
 }

 private void gagnerArgent(int gain){
  argent += gain;
 }

 private void perdreArgent(int perte){
  argent -= perte;
 }

 public Humain(int argent, String nom, String boisson) {
  this.argent = argent;
  this.nom = nom;
  this.boisson = boisson;
 }
}


